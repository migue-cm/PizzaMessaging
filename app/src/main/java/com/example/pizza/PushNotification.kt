package com.example.pizza

import android.app.Service
import android.content.Intent
import android.os.IBinder
import androidx.annotation.NonNull
import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

class PushNotification : FirebaseMessagingService() {

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        super.onMessageReceived(remoteMessage)
        Log.d(TAG, "From: ${remoteMessage.from}")
    }

    companion object {
        private const val TAG = "PushNotification"
    }


}