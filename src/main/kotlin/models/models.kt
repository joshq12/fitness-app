package models

import models.Entity as Entity
import java.time.LocalDate
interface models {
    val id: Int

    enum class Difficulty {
        BEGINNER, INTERMEDIATE, ADVANCED;

        companion object {
            fun parse(text: String): Difficulty? =
                entries.find { it.name.equals(text.trim(), ignoreCase = true) }
        }
    }

    /** Table: User (id, name, email, gender, height, current weight) */
    data class User(
        override val id: Int,
        val name: String,
        val email: String,
        val gender: String,
        val heightCm: Double,
        val currentWeightKg: Double
    ) : Entity

    /** Table: WeightExercise (id, name, muscle_group, equipment, difficulty_level, calories_per_min) */
    data class WeightExercise(
        override val id: Int,
        var name: String,
        var muscleGroup: String,
        var equipment: String,
        var difficultyLevel: Difficulty,
        var caloriesPerMin: Double
    ) : Entity {
        constructor(
            id: Int,
            name: String,
            muscleGroup: String,
            equipment: String,
            difficultyLevel: String,
            caloriesPerMin: Double
        ) : this(id, name, muscleGroup, equipment, difficultyLevel, caloriesPerMin)
    }
}
interface Entity { val id: Int }

enum class Difficulty {
    BEGINNER, INTERMEDIATE, ADVANCED;

    companion object {
        fun parse(text: String): Difficulty? =
            entries.find { it.name.equals(text.trim(), ignoreCase = true) }
    }
}

/** Table: User (id, name, email, gender, height, current weight) */
data class User(
    override val id: Int,
    var name: String,
    var email: String,
    var gender: String,
    var heightCm: Double,
    var currentWeightKg: Double
) : Entity

/** Table: WeightExercise (id, name, muscle_group, equipment, difficulty_level, calories_per_min) */
data class WeightExercise(
    override val id: Int,
    var name: String,
    var muscleGroup: String,
    var equipment: String,
    var difficultyLevel: Difficulty,
    var caloriesPerMin: Double
) : Entity

/**
 * Table: User-WeightExercise (many-to-many link with its own primary key).
 * One row = one logged workout: a user did an exercise on a date.
 */
data class UserWeightExercise(
    val workoutId: Int,          // PK
    val userId: Int,             // FK -> User
    val exerciseId: Int,         // FK -> WeightExercise
    val workoutDate: LocalDate,  // system date when logged
    var sets: Int,
    var reps: Int,
    var weightKg: Double,
    var durationMinutes: Int,
    var restSeconds: Int
) : Entity {
    override val id: Int get() = workoutId
}
