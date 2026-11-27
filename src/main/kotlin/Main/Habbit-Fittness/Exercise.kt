package controllers

import models.models

class ExerciseAPI : Store<models.WeightExercise>() {

    fun add(
        name: String, muscleGroup: String, equipment: String,
        difficultyLevel: models.Difficulty, caloriesPerMin: Double
    ): models.WeightExercise {
        validationError(name, muscleGroup, equipment, caloriesPerMin, null)
            ?.let { throw IllegalArgumentException(it) }
        val exercise = models.WeightExercise(
            newId(), name.trim(), muscleGroup.trim(), equipment.trim(), difficultyLevel, caloriesPerMin
        )
        items.add(exercise)
        return exercise
    }

    fun update(
        id: Int, name: String, muscleGroup: String, equipment: String,
        difficultyLevel: models.Difficulty, caloriesPerMin: Double
    ): Boolean {
        val exercise = findById(id) ?: return false
        if (validationError(name, muscleGroup, equipment, caloriesPerMin, id) != null) return false
        exercise.name = name.trim()
        exercise.muscleGroup = muscleGroup.trim()
        exercise.equipment = equipment.trim()
        exercise.difficultyLevel = difficultyLevel
        exercise.caloriesPerMin = caloriesPerMin
        return true
    }

    // ---- Search / filter ----
    fun search(text: String): List<models.WeightExercise> =
        items.filter { it.name.contains(text, ignoreCase = true) }

    fun filterByMuscleGroup(muscleGroup: String): List<models.WeightExercise> =
        items.filter { it.muscleGroup.equals(muscleGroup, ignoreCase = true) }

    fun filterByDifficulty(difficulty: models.Difficulty): List<models.WeightExercise> =
        items.filter { it.difficultyLevel == difficulty }

    fun filterByEquipment(equipment: String): List<models.WeightExercise> =
        items.filter { it.equipment.equals(equipment, ignoreCase = true) }

    private fun validationError(
        name: String, muscleGroup: String, equipment: String,
        caloriesPerMin: Double, ownId: Int?
    ): String? = when {
        name.isBlank() -> "Name cannot be blank."
        muscleGroup.isBlank() -> "Muscle group cannot be blank."
        equipment.isBlank() -> "Equipment cannot be blank (use 'None' for bodyweight)."
        caloriesPerMin <= 0 -> "Calories per minute must be positive."
        items.any { it.name.equals(name.trim(), ignoreCase = true) && it.id != ownId } ->
            "An exercise with that name already exists."
        else -> null
    }
}