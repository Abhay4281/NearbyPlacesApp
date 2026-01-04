package com.nearbyplacesapp.bridge

import com.facebook.react.bridge.*
import com.nearbyplacesapp.viewmodel.PlacesViewModel
import com.nearbyplacesapp.model.Place

class PlacesModule(private val reactContext: ReactApplicationContext) :
    ReactContextBaseJavaModule(reactContext) {

    override fun getName() = "PlacesModule"

    private val viewModel = PlacesViewModel(reactContext)

    @ReactMethod
    fun fetchNearbyPlaces(promise: Promise) {
        viewModel.fetchPlaces(
            onSuccess = { result ->
                val array = WritableNativeArray()
                (result as List<Place>).forEach {
                    val map = WritableNativeMap()
                    map.putString("id", it.id)
                    map.putString("name", it.name)
                    map.putDouble("latitude", it.latitude)
                    map.putDouble("longitude", it.longitude)
                    map.putDouble("distance", it.distance)
                    array.pushMap(map)
                }
                promise.resolve(array)
            },
            onError = {
                promise.reject("ERROR", it.message)
            }
        )
    }
}