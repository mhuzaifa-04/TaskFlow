package com.huzaifa.taskflow.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasks")
data class TaskEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val title: String,

    val description: String = "",

    val priority: Priority = Priority.MEDIUM,

    val category: Category = Category.PERSONAL,

    val status: TaskStatus = TaskStatus.TODO,

    val createdAt: Long = System.currentTimeMillis(),

    val updatedAt: Long = System.currentTimeMillis(),

    val dueDate: Long? = null,

    val hasReminder: Boolean = false
)