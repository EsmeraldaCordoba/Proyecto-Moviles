package cr.ac.utn.nutristatus.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import cr.ac.utn.nutristatus.data.local.entity.NutritionalEntryEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface NutritionalEntryDao {
    @Query("SELECT * FROM nutritional_entries ORDER BY timestamp DESC")
    fun observeEntries(): Flow<List<NutritionalEntryEntity>>

    @Query("SELECT * FROM nutritional_entries")
    suspend fun getAllEntries(): List<NutritionalEntryEntity>

    @Query("SELECT * FROM nutritional_entries WHERE id = :id")
    suspend fun getEntryById(id: String): NutritionalEntryEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEntry(entry: NutritionalEntryEntity)

    @Update
    suspend fun updateEntry(entry: NutritionalEntryEntity)

    @Query("DELETE FROM nutritional_entries WHERE id = :id")
    suspend fun deleteEntry(id: String)
}
