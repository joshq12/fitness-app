package todelete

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






