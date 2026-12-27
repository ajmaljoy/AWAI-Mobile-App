package com.example.awaimobileapp.data

import kotlinx.coroutines.delay

class SosRepository {
    suspend fun sendSos(): Boolean {
        delay(1500)
        return true
    }
}