package com.earthmap.satellite.map.location.map.splashModule

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.util.Log
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.earthmap.satellite.map.location.map.Ads.MyAppAds
import com.earthmap.satellite.map.location.map.R
import com.earthmap.satellite.map.location.map.Utils.MyAppClass
import com.earthmap.satellite.map.location.map.databinding.ActivitySplashBinding
import com.earthmap.satellite.map.location.map.home.Home
import com.google.android.gms.ads.AdError
import com.google.android.gms.ads.FullScreenContentCallback
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.remoteconfig.FirebaseRemoteConfig
import com.google.firebase.remoteconfig.FirebaseRemoteConfigSettings
import java.util.*

class SplashActivity : AppCompatActivity() {
    lateinit var binding: ActivitySplashBinding
    private val myHandler = Handler()
    private var isFromPlay = true
    private val TAG = "SplashLog:"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        //  addModelToFirebase(this)
        iniatRemoteConfig()

        binding.animationSplashScreen.setAnimation(R.raw.splash_anim)

        binding.goBtn.setOnClickListener {
            val intent = Intent(this@SplashActivity, Home::class.java)
            startActivity(intent)
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        myHandler.postDelayed({
            binding.goBtn.visibility = View.VISIBLE
        }, 6000)
    }
    override fun onPause() {
        myHandler.removeCallbacksAndMessages(null)
        super.onPause()
    }
    private fun iniatRemoteConfig() {
        MyAppAds.mFirebaseRemoteConfig = FirebaseRemoteConfig.getInstance()
        val configSettings = FirebaseRemoteConfigSettings.Builder()
            .setMinimumFetchIntervalInSeconds(1)
            .build()
        MyAppAds.mFirebaseRemoteConfig.setConfigSettingsAsync(configSettings)
        MyAppAds.mFirebaseRemoteConfig.fetchAndActivate()
            .addOnCompleteListener(
                this,
                OnCompleteListener<Boolean> { task ->
                    if (task.isSuccessful) {
                        val updated = task.result
                        Log.d("ConfigTAG", "Config params updated: $updated")
                    } else {
                        Log.d("ConfigTAG", "Fetch failed")
                    }
                    // ...
                })
    }

}