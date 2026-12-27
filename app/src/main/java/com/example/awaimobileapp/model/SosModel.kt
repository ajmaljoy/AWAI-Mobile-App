package com.example.awaimobileapp.model

import android.os.Handler
import android.os.Looper

class SosModel(private val repository: SosRepository = SosRepository()) {

    var status: SosStatus = SosStatus.IDLE
        private set

    private var listener: ((SosStatus) -> Unit)? = null
    private val handler = Handler(Looper.getMainLooper())

    fun setListener(newListener: ((SosStatus) -> Unit)?) {
        listener = newListener
        newListener?.invoke(status)
    }

    fun sendSos() {
        if (status == SosStatus.SENDING || status == SosStatus.SENT) return

        updateStatus(SosStatus.SENDING)

        repository.sendSos { success ->
            if (success) {
                updateStatus(SosStatus.SENT)
                handler.postDelayed({ updateStatus(SosStatus.IDLE) }, 3000)
            } else {
                updateStatus(SosStatus.FAILED)
            }
        }
    }

    fun release() {
        listener = null
        handler.removeCallbacksAndMessages(null)
        repository.cancel()
    }

    private fun updateStatus(newStatus: SosStatus) {
        status = newStatus
        listener?.invoke(newStatus)
    }
}