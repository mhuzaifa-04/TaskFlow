package com.huzaifa.taskflow.data.local.entity

enum class Priority(

    val title: String,

    val emoji: String

) {

    LOW("Low", "🟢"),

    MEDIUM("Medium", "🟡"),

    HIGH("High", "🔴")

}