package com.nearbyplacesapp

import android.app.Application
import com.facebook.react.PackageList
import com.facebook.react.ReactApplication
import com.facebook.react.ReactNativeHost
import com.facebook.react.ReactPackage
import com.facebook.react.defaults.DefaultReactNativeHost
import com.facebook.soloader.SoLoader
import com.facebook.react.BuildConfig

class MainApplication : Application(), ReactApplication {

    private val mReactNativeHost: ReactNativeHost =
        object : DefaultReactNativeHost(this) {

            override fun getUseDeveloperSupport(): Boolean =
                BuildConfig.DEBUG

            override fun getPackages(): List<ReactPackage> =
                PackageList(this).packages

            override fun getJSMainModuleName(): String = "index"
        }

//    override fun getReactNativeHost(): ReactNativeHost =
//        mReactNativeHost

    override fun onCreate() {
        super.onCreate()

        // REQUIRED to load native libraries (fixes libreact_featureflagsjni.so crash)
        SoLoader.init(this, false)
    }
}
