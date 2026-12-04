package controllers

import models.Habit

class HabitAPI : Store<Habit>() {

    fun add(name: String, category: String, targetPerWeek: Int): Habit {
        require(name.isNotBlank()) { "Name cannot be blank" }
        require(targetPerWeek in 1..7) { "Target per week must be 1-7" }
        val habit = Habit(newId(), name.trim(), category.trim(), targetPerWeek)
        items.add(habit)
        return habit
    }

    fun update(id: Int, name: String, category: String, targetPerWeek: Int): Boolean {
        if (name.isBlank() || targetPerWeek !in 1..7) return false
        val habit = findById(id) ?: return false
        habit.name = name.trim()
        habit.category = category.trim()
        habit.targetPerWeek = targetPerWeek
        return true
    }

    // ---- Search / filter ----
    fun search(text: String): List<Habit> =
        items.filter { it.name.contains(text, ignoreCase = true) }

    fun filterByCategory(category: String): List<Habit> =
        items.filter { it.category.equals(category, ignoreCase = true) }
}