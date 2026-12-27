package com.example.awaimobileapp.model

import android.os.Handler
import android.os.Looper

class SosRepository {

    private val handler = Handler(Looper.getMainLooper())

    fun sendSos(onResult: (Boolean) -> Unit) {
        handler.postDelayed({ onResult(true) }, 1500)
    }

    fun cancel() {
        handler.removeCallbacksAndMessages(null)
    }
}