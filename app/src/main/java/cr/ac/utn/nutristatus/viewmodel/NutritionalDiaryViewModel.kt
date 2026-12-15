package cr.ac.utn.nutristatus.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import cr.ac.utn.nutristatus.domain.model.NutritionalEntry
import cr.ac.utn.nutristatus.domain.repository.NutritionalDiaryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class NutritionalDiaryViewModel(
    private val repository: NutritionalDiaryRepository
) : ViewModel() {

    val entries: StateFlow<List<NutritionalEntry>> = repository.observeEntries()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun addEntry(entry: NutritionalEntry, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.insertEntry(entry)
            onComplete?.invoke()
        }
    }

    fun updateEntry(entry: NutritionalEntry, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.updateEntry(entry)
            onComplete?.invoke()
        }
    }

    fun deleteEntry(id: String, onComplete: (() -> Unit)? = null) {
        viewModelScope.launch {
            repository.deleteEntry(id)
            onComplete?.invoke()
        }
    }

    fun filterEntries(query: String, currentList: List<NutritionalEntry>): List<NutritionalEntry> {
        if (query.isBlank()) return currentList
        return currentList.filter {
            it.title.contains(query, ignoreCase = true) ||
            it.description.contains(query, ignoreCase = true)
        }
    }

    class Factory(
        private val repository: NutritionalDiaryRepository
    ) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(NutritionalDiaryViewModel::class.java)) {
                return NutritionalDiaryViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
