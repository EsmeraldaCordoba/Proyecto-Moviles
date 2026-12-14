package cr.ac.utn.nutristatus.domain.repository

import cr.ac.utn.nutristatus.domain.model.NutritionalEntry
import kotlinx.coroutines.flow.Flow

interface NutritionalDiaryRepository {
    fun observeEntries(): Flow<List<NutritionalEntry>>
    suspend fun getEntries(): List<NutritionalEntry>
    suspend fun insertEntry(entry: NutritionalEntry)
    suspend fun updateEntry(entry: NutritionalEntry)
    suspend fun deleteEntry(id: String)
}
