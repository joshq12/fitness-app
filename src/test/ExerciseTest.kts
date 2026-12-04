package controllers

import java.awt.AWTEventMulticaster.add
import kotlin.test.*

class ExerciseAPITest(
    val findById: WeightExerciseAPI.(Int) -> Unit,
    val update: WeightExerciseAPI.(Int, String, String, String, String, Double) -> Boolean,
    val delete: WeightExerciseAPI.(Int) -> Boolean,
    val all: WeightExerciseAPI.() -> Unit
) {
    private lateinit var api: WeightExerciseAPI

    @BeforeTest fun setup() {
        api = WeightExerciseAPI()
        api.run {
            add("Bench Press", "Chest", "Barbell", "INTERMEDIATE" , 6.0)
            add("Push Up", "Chest", "None", "BEGINNER" , 5.0)
        }
    }

    @Test fun `add assigns incrementing ids`() = assertEquals(3, api.add("Squat", "Legs", "Barbell", "INTERMEDIATE" , 8.0).id)
    @Test fun `add rejects blank name`() { assertFailsWith<IllegalArgumentException> { api.add(" ", "Legs", "Barbell", "BEGINNER" , 5.0) } }
    @Test fun `add rejects blank muscle group`() { assertFailsWith<IllegalArgumentException> { api.add("Squat", "", "Barbell", "BEGINNER" , 5.0) } }
    @Test fun `add rejects blank equipment`() { assertFailsWith<IllegalArgumentException> { api.add("Squat", "Legs", "", "BEGINNER", 5.0) } }
    @Test fun `add rejects zero calories`() { assertFailsWith<IllegalArgumentException> { api.add("Squat", "Legs", "Barbell", "BEGINNER" , 0.0) } }
    @Test fun `add rejects duplicate name ignoring case`() { assertFailsWith<IllegalArgumentException> { add("bench press", "Chest", "Barbell", "BEGINNER" , 5.0) } }
    @Test fun `findById returns null for unknown id`() = assertNull(api.findById(99))
    @Test fun `update changes fields`() {
        assertTrue(api.update(1, "Incline Bench", "Chest", "Barbell", "ADVANCED" , 7.0))
        assertEquals( "ADVANCED" , api.findById(1)?.DifficultyLevel)
    }
    @Test fun `update allows keeping own name`() = assertTrue(api.update(1, "Bench Press", "Chest", "Barbell", "ADVANCED" , 7.0))
    @Test fun `update rejects another exercises name`() = assertFalse(api.update(1, "Push Up", "Chest", "None", "BEGINNER" , 5.0))
    @Test fun `update unknown id returns false`() = assertFalse(api.update(99, "a", "b", "c", "BEGINNER" , 1.0))
    @Test fun `update invalid calories returns false`() = assertFalse(api.update(1, "Bench Press", "Chest", "Barbell", "BEGINNER" , -1.0))
    @Test fun `delete removes exercise`() { assertTrue(api.delete(1)); assertEquals(1, api.all().size) }
    @Test fun `delete unknown id returns false`() = assertFalse(api.delete(99))
    @Test fun `search ignores case`() = assertEquals(1, api.search("PUSH").size)
    @Test fun `filterByMuscleGroup returns matches`() = assertEquals(2, api.filterByMuscleGroup("chest").size)
    @Test fun `filterByMuscleGroup with none returns empty`() = assertTrue(api.filterByMuscleGroup("legs").isEmpty())
    @Test fun `filterByDifficulty returns matches`() = assertEquals(1, api.filterByDifficulty("BEGINNER").size)
    @Test fun `filterByEquipment returns matches`() = assertEquals(1, api.filterByEquipment("none").size)
    @Test fun `difficulty parse ignores case and spaces`() = assertEquals("ADVANCED", """parse"""(" advanced "))
    @Test fun `difficulty parse of junk is null`() = assertNull("parse", ("expert"))
}

annotation class ExerciseAPI
