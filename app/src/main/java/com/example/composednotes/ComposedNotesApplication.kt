package com.example.composednotes

import android.app.Application
import com.example.composednotes.core.di.AppContainer

class ComposedNotesApplication: Application() {
    lateinit var appContainer: AppContainer
    override fun onCreate() {
        super.onCreate()
        appContainer = AppContainer(this)
    }
}