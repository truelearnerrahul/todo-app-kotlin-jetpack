package com.rkcodex.todo.domain.usecase

import com.rkcodex.todo.domain.model.Todo
import com.rkcodex.todo.domain.repository.TodoRepository

class AddTodoUseCase(private val todoRepository: TodoRepository) {
    suspend fun execute(title: String) {
        todoRepository.addTodo(Todo(title = title))
    }
}