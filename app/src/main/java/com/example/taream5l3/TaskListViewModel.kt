package com.example.taream5l3

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TaskListViewModel : ViewModel() {

    private val tasks = MutableLiveData<List<Task>>()

    init {
        loadTasks()
    }

    fun getTasks(): LiveData<List<Task>> {
        return tasks
    }

    private fun loadTasks() {
        val taskList = listOf(
            Task("Estudiar Android"),
            Task("Hacer tarea MVVM"),
            Task("Practicar RecyclerView")
        )
        tasks.value = taskList
    }

    fun updateTask(task: Task, isCompleted: Boolean) {
        task.isCompleted = isCompleted
        tasks.value = tasks.value // fuerza actualización
    }
}
