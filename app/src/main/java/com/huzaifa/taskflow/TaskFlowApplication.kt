package com.huzaifa.taskflow

import android.app.Application
import com.huzaifa.taskflow.data.AppContainer

class TaskFlowApplication : Application() {

    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()

        container = AppContainer(this)
    }
}