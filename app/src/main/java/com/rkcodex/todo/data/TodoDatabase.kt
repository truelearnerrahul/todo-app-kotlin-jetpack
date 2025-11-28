package com.rkcodex.todo.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.rkcodex.todo.data.dao.TodoDao
import com.rkcodex.todo.data.entity.TodoEntity

@Database(entities = [TodoEntity::class], version = 1, exportSchema = false)
abstract class TodoDatabase: RoomDatabase() {
    abstract fun todoDao(): TodoDao

}