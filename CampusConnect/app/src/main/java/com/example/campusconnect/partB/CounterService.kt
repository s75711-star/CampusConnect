package com.example.campusconnect.partB

import android.app.Service
import android.content.Intent
import android.os.Binder
import android.os.IBinder
import android.os.Process
import android.util.Log

class CounterService : Service() {

    inner class LocalBinder : Binder() {
        fun getService(): CounterService = this@CounterService
    }

    private val binder = LocalBinder()
    private var counter = 0

    override fun onCreate() {
        super.onCreate()
        Log.d("LAB", "Service onCreate")
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        Log.d("LAB", "Service onStartCommand (started service)")
        return START_NOT_STICKY
    }

    override fun onBind(intent: Intent): IBinder = binder

    override fun onUnbind(intent: Intent?): Boolean {
        Log.d("LAB", "Service onUnbind")
        return super.onUnbind(intent)
    }

    override fun onDestroy() {
        Log.d("LAB", "Service onDestroy")
        super.onDestroy()
    }

    fun nextNumber(): Int = ++counter
    fun pid(): Int = Process.myPid()
}