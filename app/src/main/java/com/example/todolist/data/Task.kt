package com.example.todolist.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "task_table")
data class Task(
            @PrimaryKey(autoGenerate = true)
            val id: Int = 0,
            val title: String = "",
            val description: String,
            val createdAt: Long,              // Auto set
            val dueDateTime: Long? = null,    // Optional user input
            val isFailed: Boolean = false,
            val isCompleted: Boolean = false
) : Serializable
