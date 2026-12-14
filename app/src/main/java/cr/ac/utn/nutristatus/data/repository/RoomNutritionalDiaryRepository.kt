package cr.ac.utn.nutristatus.data.repository

import cr.ac.utn.nutristatus.data.local.dao.NutritionalEntryDao
import cr.ac.utn.nutristatus.data.local.entity.NutritionalEntryEntity
import cr.ac.utn.nutristatus.domain.model.NutritionalEntry
import cr.ac.utn.nutristatus.domain.repository.NutritionalDiaryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class RoomNutritionalDiaryRepository(
    private val entryDao: NutritionalEntryDao
) : NutritionalDiaryRepository {

    override fun observeEntries(): Flow<List<NutritionalEntry>> {
        return entryDao.observeEntries().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override suspend fun getEntries(): List<NutritionalEntry> {
        return entryDao.getAllEntries().map { it.toDomain() }
    }

    override suspend fun insertEntry(entry: NutritionalEntry) {
        entryDao.insertEntry(NutritionalEntryEntity.fromDomain(entry))
    }

    override suspend fun updateEntry(entry: NutritionalEntry) {
        entryDao.updateEntry(NutritionalEntryEntity.fromDomain(entry))
    }

    override suspend fun deleteEntry(id: String) {
        entryDao.deleteEntry(id)
    }
}
