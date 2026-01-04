package com.nearbyplacesapp.location

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class LocationProvider(context: Context){

    private val fusedClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    suspend fun getCurrentLocation(): Location =
        suspendCancellableCoroutine { cont ->
            fusedClient.lastLocation
                .addOnSuccessListener{ location ->
                    if(location!=null){
                        cont.resume(location)
                    }else{
                        cont.resumeWithException(Exception("Location Unavailable"))
                    }
                }.addOnFailureListener{
                    cont.resumeWithException(it)
                }
        }
}