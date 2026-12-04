package controllers

import java.time.LocalDate
import kotlin.test.*

class WorkoutLogAPITest {
    private lateinit var users: UserAPI
    private lateinit var exercises: WeightExerciseAPI
    private lateinit var api: WorkoutAPI


    @BeforeTest fun setup() {
        users = UserAPI(); exercises = WeightExerciseAPI(); api = WorkoutAPI(users, exercises)
        users.add("A", "a@x.com", "Female", 170.0, 60.0)   // id 1
        users.add("B", "b@x.com", "Male", 180.0, 80.0)     // id 2
        exercises.add("Bench Press", "Chest", "Barbell", "INTERMEDIATE" , 6.0)  // id 1
        exercises.add("Squat", "Legs", "Barbell", "INTERMEDIATE" , 8.0)         // id 2
        exercises.add("Push Up", "Chest", "None", "BEGINNER" , 5.0)             // id 3
    }

    @Test fun `log creates entry with system date`() {
        val e = api.log(1, 1, 3, 10, 50.0, 20, 60)
        assertEquals(1, e.workoutId)
        assertEquals(LocalDate.now(), e.workoutDate)
    }
    @Test fun `log accepts explicit date`() = assertEquals(LocalDate.of(2026, 1, 5), api.log(1, 1, 3, 10, 50.0, 20, 60, LocalDate.of(2026, 1, 5)).workoutDate)
    @Test fun `log unknown user throws`() { assertFailsWith<IllegalArgumentException> { api.log(9, 1, 3, 10, 50.0, 20, 60) } }
    @Test fun `log unknown exercise throws`() { assertFailsWith<IllegalArgumentException> { api.log(1, 9, 3, 10, 50.0, 20, 60) } }
    @Test fun `log rejects zero sets`() { assertFailsWith<IllegalArgumentException> { api.log(1, 1, 0, 10, 50.0, 20, 60) } }
    @Test fun `log rejects zero reps`() { assertFailsWith<IllegalArgumentException> { api.log(1, 1, 3, 0, 50.0, 20, 60) } }
    @Test fun `log rejects negative weight`() { assertFailsWith<IllegalArgumentException> { api.log(1, 1, 3, 10, -1.0, 20, 60) } }
    @Test fun `log allows zero weight for bodyweight`() = assertEquals(0.0, api.log(1, 3, 3, 10, 0.0, 20, 60).weightKg)
    @Test fun `log rejects zero duration`() { assertFailsWith<IllegalArgumentException> { api.log(1, 1, 3, 10, 50.0, 0, 60) } }
    @Test fun `log rejects negative rest`() { assertFailsWith<IllegalArgumentException> { api.log(1, 1, 3, 10, 50.0, 20, -1) } }
    @Test fun `same user can log same exercise twice`() {
        val first = api.log(1, 1, 3, 10, 50.0, 20, 60)
        val second = api.log(1, 1, 3, 10, 55.0, 20, 60)
        assertNotEquals(first.workoutId, second.workoutId)
        assertEquals(2, api.logsForUser(1).size)
    }
    @Test fun `update changes fields`() {
        api.log(1, 1, 3, 10, 50.0, 20, 60)
        assertTrue(api.update(1, 5, 5, 80.0, 30, 120))
        assertEquals(80.0, api.findById(1)?.weightKg)
    }
    @Test fun `update unknown id returns false`() = assertFalse(api.update(99, 3, 10, 50.0, 20, 60))
    @Test fun `update invalid data returns false`() { api.log(1, 1, 3, 10, 50.0, 20, 60); assertFalse(api.update(1, 0, 10, 50.0, 20, 60)) }
    @Test fun `delete removes workout`() { api.log(1, 1, 3, 10, 50.0, 20, 60); assertTrue(api.delete(1)); assertTrue(api.all().isEmpty()) }
    @Test fun `delete unknown id returns false`() = assertFalse(api.delete(99))
    @Test fun `removeAllForUser clears their workouts only`() {
        api.log(1, 1, 3, 10, 50.0, 20, 60); api.log(2, 1, 3, 10, 50.0, 20, 60)
        api.removeAllForUser(1)
        assertTrue(api.logsForUser(1).isEmpty()); assertEquals(1, api.logsForUser(2).size)
    }
    @Test fun `removeAllForExercise clears its workouts`() {
        api.log(1, 1, 3, 10, 50.0, 20, 60); api.removeAllForExercise(1)
        assertTrue(api.logsForExercise(1).isEmpty())
    }
    @Test fun `logsForUser and logsForExercise filter correctly`() {
        api.log(1, 1, 3, 10, 50.0, 20, 60); api.log(2, 1, 3, 10, 50.0, 20, 60); api.log(1, 2, 3, 10, 50.0, 20, 60)
        assertEquals(2, api.logsForUser(1).size)
        assertEquals(2, api.logsForExercise(1).size)
    }
}