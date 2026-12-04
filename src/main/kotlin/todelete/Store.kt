package controllers

import todelete.Entity

/** Shared in-memory storage logic so every API shares it instead of duplicating it (DRY). */
abstract class Store<T : Entity> {
    protected val items = mutableListOf<T>()
    private var nextId = 1

    protected fun newId(): Int = nextId++

    fun all(): List<T> = items.toList()
    fun findById(id: Int): T? = items.find { it.id == id }
    fun delete(id: Int): Boolean = items.removeIf { it.id == id }
}