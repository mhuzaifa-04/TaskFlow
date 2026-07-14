package com.huzaifa.taskflow.data

import android.content.Context
import com.huzaifa.taskflow.data.local.database.DatabaseProvider
import com.huzaifa.taskflow.data.repository.TaskRepository

class AppContainer(context: Context) {

    private val database =
        DatabaseProvider.getDatabase(context)

    val taskRepository =
        TaskRepository(database.taskDao())
}