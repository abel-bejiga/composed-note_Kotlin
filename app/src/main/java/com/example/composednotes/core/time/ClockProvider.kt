package com.example.composednotes.core.time

interface ClockProvider {
    fun currentTimeMillis(): Long
}