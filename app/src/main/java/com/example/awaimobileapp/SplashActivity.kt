package com.example.awaimobileapp

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.awaimobileapp.databinding.ActivitySplashBinding

/**
 * Splash screen (with AWAI advertising) shown when the app opens.
 * Shows the AWAI logo text and phrase for a short time, then opens MainActivity.
 * No animations or extra libraries, to keep the app light.
 */
class SplashActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashBinding
    private val handler = Handler(Looper.getMainLooper())
    private val openMain = Runnable {
        startActivity(Intent(this, MainActivity::class.java))
        finish()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT)
        )
        binding = ActivitySplashBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Kept short: someone opening this app may need help quickly.
        handler.postDelayed(openMain, SPLASH_DURATION_MS)
    }

    override fun onDestroy() {
        // If the user leaves during the splash, don't open the main screen afterwards.
        handler.removeCallbacks(openMain)
        super.onDestroy()
    }

    companion object {
        private const val SPLASH_DURATION_MS = 2000L
    }
}
