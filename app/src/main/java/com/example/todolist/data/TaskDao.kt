package com.example.todolist.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {
            @Query("SELECT * FROM task_table ORDER BY isCompleted ASC, createdAt DESC")
            fun getAllTasks(): Flow<List<Task>>

            @Insert(onConflict = OnConflictStrategy.REPLACE)
            suspend fun insertTask(task: Task)

            @Update
            suspend fun updateTask(task: Task)

            @Delete
            suspend fun deleteTask(task: Task)
}
