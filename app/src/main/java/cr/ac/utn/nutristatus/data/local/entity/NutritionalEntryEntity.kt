package cr.ac.utn.nutristatus.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import cr.ac.utn.nutristatus.domain.model.NutritionalEntry
import java.util.Date

@Entity(tableName = "nutritional_entries")
data class NutritionalEntryEntity(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val imageUri: String?,
    val timestamp: Date
) {
    fun toDomain(): NutritionalEntry {
        return NutritionalEntry(
            id = id,
            title = title,
            description = description,
            imageUri = imageUri,
            timestamp = timestamp
        )
    }

    companion object {
        fun fromDomain(entry: NutritionalEntry): NutritionalEntryEntity {
            return NutritionalEntryEntity(
                id = entry.id,
                title = entry.title,
                description = entry.description,
                imageUri = entry.imageUri,
                timestamp = entry.timestamp
            )
        }
    }
}
