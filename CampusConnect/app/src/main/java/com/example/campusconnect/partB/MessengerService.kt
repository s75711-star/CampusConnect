package com.example.campusconnect.partB

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.os.Looper
import android.os.Message
import android.os.Messenger
import android.os.Process
import android.os.RemoteException
import android.util.Log
import androidx.core.os.bundleOf

class MessengerService : Service() {

    companion object {
        const val MSG_HELLO = 1
        const val MSG_REPLY = 2
        const val KEY_TEXT = "text"
        const val KEY_PID = "pid"
    }

    private class IncomingHandler(looper: Looper) : Handler(looper) {
        override fun handleMessage(msg: Message) {
            when (msg.what) {
                MSG_HELLO -> {
                    val text = msg.data.getString(KEY_TEXT).orEmpty().take(100)
                    val reply = Message.obtain(null, MSG_REPLY).apply {
                        data = bundleOf(
                            KEY_TEXT to "Service received: $text",
                            KEY_PID to Process.myPid()
                        )
                    }
                    try {
                        msg.replyTo?.send(reply)
                    } catch (e: RemoteException) {
                        Log.w("LAB", "Client is gone")
                    }
                }
                else -> super.handleMessage(msg)
            }
        }
    }

    private lateinit var messenger: Messenger

    override fun onCreate() {
        super.onCreate()
        messenger = Messenger(IncomingHandler(Looper.getMainLooper()))
    }

    override fun onBind(intent: Intent): IBinder = messenger.binder
}