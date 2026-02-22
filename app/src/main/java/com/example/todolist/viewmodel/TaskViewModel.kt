package com.example.todolist.viewmodel

import androidx.lifecycle.*
import com.example.todolist.data.Task
import com.example.todolist.data.TaskRepository
import kotlinx.coroutines.launch

class TaskViewModel(
            private val repository: TaskRepository
) : ViewModel() {

            val allTasks: LiveData<List<Task>> =
                        repository.allTasks.asLiveData()

            fun insert(task: Task) {
                        viewModelScope.launch {
                                    repository.insert(task)
                        }
            }

            fun update(task: Task) {
                        viewModelScope.launch {
                                    repository.update(task)
                        }
            }

            fun delete(task: Task) {
                        viewModelScope.launch {
                                    repository.delete(task)
                        }
            }
}
