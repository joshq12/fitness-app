/*
package models

import maybe.Entity
import maybe.models

import views.MenuView

fun main(MenuView: MenuView.(models.User, Exercise, WorkoutLog) -> Unit) {
    val users = User()
    val exercises = Exercise()
    val logs = WorkoutLog(users, exercises)
    loadSampleData(
        users,
        exercises,
        logs,
        log = TODO(),
        add = TODO(),
    )
    MenuView(users, exercises, logs).run()
}

fun MenuView(user: models.User, logs: WorkoutLog) {

}

private fun loadSampleData(
    users: User,
    exercises: Exercise,
    logs: WorkoutLog,
    log: WorkoutLog.(Int, Int, Int, Int, Double, Int, Int) -> Unit,
    add: Exercise.(String, String, String, String, Double) -> Unit
) {
    users.add("Aoife Murphy", "aoife@example.com", "Female", 168.0, 62.5)
    users.add("Conor Walsh", "conor@example.com", "Male", 180.0, 82.0)
    users.add("Niamh Byrne", "niamh@example.com", "Female", 172.0, 68.0)

    exercises.add("Bench Press", "Chest", "Barbell", "INTERMEDIATE", 6.0)
    exercises.add("Squat", "Legs", "Barbell", "INTERMEDIATE", 8.0)
    exercises.add("Push Up", "Chest", "None", "BEGINNER" , 5.0)
    exercises.add("Deadlift", "Back", "Barbell", "ADVANCED" , 9.0)

    logs.log(1, 1, 4, 8, 60.0, 20, 90)
    logs.log(1, 2, 5, 5, 80.0, 25, 120)
    logs.log(1, 1, 4, 6, 62.5, 20, 90)
    logs.log(2, 1, 3, 10, 70.0, 18, 60)
    logs.log(2, 3, 3, 15, 0.0, 10, 45)
}

annotation class WorkoutLog

annotation class Exercise

*/
/** A goal/routine the user wants to build, e.g. "Run regularly" (target = sessions per week). *//*

data class Habit(
    override val id: Int,
    var name: String,
    var category: String,
    var targetPerWeek: Int
) : Entity
*/
