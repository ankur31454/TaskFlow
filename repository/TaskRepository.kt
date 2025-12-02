package com.example.taskflow.repository

import androidx.lifecycle.LiveData
import com.example.taskflow.data.Task
import com.example.taskflow.data.TaskDao

class TaskRepository(private val dao: TaskDao) {

    val allTasks: LiveData<List<Task>> = dao.getAllTasks()

    suspend fun addTask(task: Task) = dao.insert(task)
    suspend fun updateTask(task: Task) = dao.update(task)
    suspend fun deleteTask(task: Task) = dao.delete(task)
}
