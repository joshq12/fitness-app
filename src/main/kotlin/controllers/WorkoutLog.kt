package controllers

    import models.User
    import models.UserWeightExercise
    import models.WeightExercise
    import java.time.LocalDate

    /**
     * Manages the many-to-many relationship (User-WeightExercise).
     * Each entry is one logged workout, so a user can log the same exercise many times.
     */
    class WorkoutLog(
        private val users: UserAPI,
        private val exercises: ExerciseAPI
    ) : Store<UserWeightExercise>() {

        fun log(
            userId: Int, exerciseId: Int, sets: Int, reps: Int, weightKg: Double,
            durationMinutes: Int, restSeconds: Int, workoutDate: LocalDate = LocalDate.now()
        ): UserWeightExercise {
            requireNotNull(users.findById(userId)) { "User $userId not found." }
            requireNotNull(exercises.findById(exerciseId)) { "Exercise $exerciseId not found." }
            validationError(sets, reps, weightKg, durationMinutes, restSeconds)
                ?.let { throw IllegalArgumentException(it) }
            val entry = UserWeightExercise(
                newId(), userId, exerciseId, workoutDate, sets, reps, weightKg, durationMinutes, restSeconds
            )
            items.add(entry)
            return entry
        }

        fun update(
            workoutId: Int, sets: Int, reps: Int, weightKg: Double,
            durationMinutes: Int, restSeconds: Int
        ): Boolean {
            val entry = findById(workoutId) ?: return false
            if (validationError(sets, reps, weightKg, durationMinutes, restSeconds) != null) return false
            entry.sets = sets
            entry.reps = reps
            entry.weightKg = weightKg
            entry.durationMinutes = durationMinutes
            entry.restSeconds = restSeconds
            return true
        }

        // Call when a user/exercise is deleted so no orphan workouts remain.
        fun removeAllForUser(userId: Int) = items.removeIf { it.userId == userId }
        fun removeAllForExercise(exerciseId: Int) = items.removeIf { it.exerciseId == exerciseId }

        fun logsForUser(userId: Int): List<UserWeightExercise> = items.filter { it.userId == userId }
        fun logsForExercise(exerciseId: Int): List<UserWeightExercise> = items.filter { it.exerciseId == exerciseId }

        private fun validationError(
            sets: Int, reps: Int, weightKg: Double, durationMinutes: Int, restSeconds: Int
        ): String? = when {
            sets <= 0 -> "Sets must be at least 1."
            reps <= 0 -> "Reps must be at least 1."
            weightKg < 0 -> "Weight cannot be negative (use 0 for bodyweight)."
            durationMinutes <= 0 -> "Duration must be at least 1 minute."
            restSeconds < 0 -> "Rest seconds cannot be negative."
            else -> null
        }
    }

