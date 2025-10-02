package com.icc.practica5

import android.app.Application
import com.parse.Parse

class ParseInt: Application(){
    override fun onCreate() {
        super.onCreate()
        Parse.initialize(
            Parse.Configuration.Builder(this)
                .applicationId("HBOJCf0ys1lGztWmUX52Yffv2uyKtYf1F42h1o80")
                .clientKey("2QYfTFQeetdpNa2eLvyX1pw1OUeFMRU3rOkJ6Tto")
                .server("https://parseapi.back4app.com/")
                .build()
        )
    }
}