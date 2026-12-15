package cr.ac.utn.nutristatus.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import cr.ac.utn.nutristatus.data.local.converter.Converters
import cr.ac.utn.nutristatus.data.local.dao.AppointmentDao
import cr.ac.utn.nutristatus.data.local.dao.NutritionalEntryDao
import cr.ac.utn.nutristatus.data.local.entity.AppointmentEntity
import cr.ac.utn.nutristatus.data.local.entity.NutritionalEntryEntity

@Database(
    entities = [AppointmentEntity::class, NutritionalEntryEntity::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class NutriStatusDatabase : RoomDatabase() {

    abstract fun appointmentDao(): AppointmentDao
    abstract fun nutritionalEntryDao(): NutritionalEntryDao

    companion object {
        @Volatile
        private var INSTANCE: NutriStatusDatabase? = null

        fun getDatabase(context: Context): NutriStatusDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NutriStatusDatabase::class.java,
                    "nutristatus_database"
                )
                .fallbackToDestructiveMigration(true)
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
