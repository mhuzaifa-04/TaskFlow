package com.huzaifa.taskflow.data.local.entity


enum class Category(

    val title: String,
    val emoji: String

) {

    STUDY("Study", "📚"),

    WORK("Work", "💼"),

    PERSONAL("Personal", "👤"),

    ISLAMIC("Islamic", "🕌"),

    HEALTH("Health", "💪"),

    FINANCE("Finance", "💰"),

    SHOPPING("Shopping", "🛒")

}