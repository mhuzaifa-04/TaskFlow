package com.huzaifa.taskflow.data.local.converters

import androidx.room.TypeConverter
import com.huzaifa.taskflow.data.local.entity.Category
import com.huzaifa.taskflow.data.local.entity.Priority

class Converters {

    @TypeConverter
    fun fromPriority(priority: Priority): String {
        return priority.name
    }

    @TypeConverter
    fun toPriority(value: String): Priority {
        return Priority.valueOf(value)
    }

    @TypeConverter
    fun fromCategory(category: Category): String {
        return category.name
    }

    @TypeConverter
    fun toCategory(value: String): Category {
        return Category.valueOf(value)
    }
}