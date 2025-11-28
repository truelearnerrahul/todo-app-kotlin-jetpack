package com.rkcodex.todo.data.repository

import com.rkcodex.todo.data.dao.TodoDao
import com.rkcodex.todo.data.entity.TodoEntity
import com.rkcodex.todo.domain.model.Todo
import com.rkcodex.todo.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class TodoRepositoryImpl(private val dao: TodoDao): TodoRepository {
    override fun getTodos(): Flow<List<Todo>> {
        return dao.getAllTodos().map { list ->
            list.map {
                Todo(
                    id = it.id,
                    title = it.title,
                    isDone = it.isDone
                )
            }
        }
    }

    override suspend fun addTodo(todo: Todo) {
        return dao.insert(TodoEntity(title = todo.title, isDone = todo.isDone))
    }

    override suspend fun updateTodo(todo: Todo) {
        return dao.update(TodoEntity(id = todo.id, title = todo.title, isDone = todo.isDone))
    }

    override suspend fun deleteTodo(todo: Todo) {
        return dao.delete(TodoEntity(id = todo.id, title = todo.title, isDone = todo.isDone))
    }

}