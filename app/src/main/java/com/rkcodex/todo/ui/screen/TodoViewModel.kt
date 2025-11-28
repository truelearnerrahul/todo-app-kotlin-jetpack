package com.rkcodex.todo.ui.screen

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.rkcodex.todo.data.TodoDatabase
import com.rkcodex.todo.data.repository.TodoRepositoryImpl
import com.rkcodex.todo.domain.model.Todo
import com.rkcodex.todo.domain.usecase.AddTodoUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

open class TodoViewModel(application: Application): AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application,
        TodoDatabase::class.java,
        "todo_db").build()

    private val todoRepository = TodoRepositoryImpl(db.todoDao())
    private val addUseCase = AddTodoUseCase(todoRepository)

    open val todos = todoRepository.getTodos().stateIn(
        viewModelScope, SharingStarted.Lazily, emptyList()
    )

    fun addTodo(title:String){
        viewModelScope.launch {
            addUseCase.execute(title)
        }
    }

    fun toggleTodoDone(todo: Todo){
        viewModelScope.launch {
            todoRepository.updateTodo(todo.copy(isDone = !todo.isDone))
        }
    }

    fun editTodo(todo: Todo, newTitle: String){
        viewModelScope.launch {
            if(newTitle.isNotBlank()){
                todoRepository.updateTodo(todo.copy(title = newTitle))
            }
        }
    }

    fun delete(todo: Todo){
        viewModelScope.launch {
            todoRepository.deleteTodo(todo)
        }
    }
}
