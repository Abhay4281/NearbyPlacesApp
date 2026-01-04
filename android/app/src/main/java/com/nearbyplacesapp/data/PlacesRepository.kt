package com.nearbyplacesapp.data

import android.content.Context
import com.nearbyplacesapp.location.LocationProvider
import com.nearbyplacesapp.model.Place
import kotlin.math.*

class PlacesRepository(context: Context) {

    private val locationProvider = LocationProvider(context)

    suspend fun getNearbyPlaces(): List<Place> {
        val location = locationProvider.getCurrentLocation()

        val baseLat = location.latitude
        val baseLng = location.longitude

        return listOf(
            Place("1", "Coffee Shop", baseLat + 0.001, baseLng + 0.001, 0.5),
            Place("2", "Restaurant", baseLat + 0.002, baseLng - 0.001, 0.8)
        )
    }
}