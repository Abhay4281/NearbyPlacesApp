package com.nearbyplacesapp.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nearbyplacesapp.data.PlacesRepository
import kotlinx.coroutines.launch

class PlacesViewModel(context: Context) : ViewModel() {

    private val repository = PlacesRepository(context)

    fun fetchPlaces(
        onSuccess: (Any) -> Unit,
        onError: (Throwable) -> Unit
    ) {
        viewModelScope.launch {
            try {
                val places = repository.getNearbyPlaces()
                onSuccess(places)
            } catch (e: Exception) {
                onError(e)
            }
        }
    }
}