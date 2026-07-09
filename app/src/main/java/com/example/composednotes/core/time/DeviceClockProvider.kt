package com.example.composednotes.core.time

class DeviceClockProvider: ClockProvider {
        override fun currentTimeMillis(): Long {
            return System.currentTimeMillis()
        }
}