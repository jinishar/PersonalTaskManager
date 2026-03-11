package com.example.taskmanager

import android.app.Application

class TaskManagerApplication : Application() {
    val database by lazy { TaskDatabase.getDatabase(this) }
    val repository by lazy { TaskRepository(database.taskDao()) }
}
