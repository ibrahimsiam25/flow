package com.siam.myapplication

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch



class MainViewModel : ViewModel() {

    private val names = listOf(
        "Ahmed", "alaa", "aya", "Ayman", "bassem", "hossam", "mohamed", "mostafa", "sami"
    )

    private val _searchQuery = MutableSharedFlow<String>(replay = 1)


    private val _searchResults = MutableStateFlow<List<String>>(names)
    val searchResults: StateFlow<List<String>> = _searchResults

    init {
        viewModelScope.launch {
            _searchQuery.collect { query ->
                val filtered = if (query.isBlank()) names
                else names.filter { it.startsWith(query, ignoreCase = true) }
                _searchResults.value = filtered
            }
        }
    }


    fun onSearchTextChanged(query: String) {
        viewModelScope.launch {
            _searchQuery.emit(query)
        }
    }
}