package com.example.todolist

import android.app.Application
import com.example.todolist.data.AppDatabase
import com.example.todolist.data.TaskRepository

class TodoApplication : Application() {

            // Database (created once)
            val database by lazy {
                        AppDatabase.getDatabase(this)
            }

            // Repository (created once)
            val repository by lazy {
                        TaskRepository(database.taskDao())
            }
}
