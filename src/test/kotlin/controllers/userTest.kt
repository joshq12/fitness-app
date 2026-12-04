package controllers

import kotlin.test.*

class UserAPITest {
    private lateinit var api: UserAPI

    @BeforeTest fun setup() { api = UserAPI(); api.add("Aoife Murphy", "aoife@example.com", "Female", 168.0, 62.5) }

    @Test fun `add assigns incrementing ids`() = assertEquals(2, api.add("Conor", "c@x.com", "Male", 180.0, 80.0).id)
    @Test fun `add trims whitespace`() = assertEquals("Conor", api.add("  Conor ", "c@x.com", "Male", 180.0, 80.0).name)
    @Test fun `add rejects blank name`() { assertFailsWith<IllegalArgumentException> { api.add(" ", "c@x.com", "Male", 180.0, 80.0) } }
    @Test fun `add rejects invalid email`() { assertFailsWith<IllegalArgumentException> { api.add("C", "not-an-email", "Male", 180.0, 80.0) } }
    @Test fun `add rejects duplicate email ignoring case`() { assertFailsWith<IllegalArgumentException> { api.add("C", "AOIFE@example.com", "Male", 180.0, 80.0) } }
    @Test fun `add rejects blank gender`() { assertFailsWith<IllegalArgumentException> { api.add("C", "c@x.com", "", 180.0, 80.0) } }
    @Test fun `add rejects zero height`() { assertFailsWith<IllegalArgumentException> { api.add("C", "c@x.com", "Male", 0.0, 80.0) } }
    @Test fun `add rejects unrealistic height`() { assertFailsWith<IllegalArgumentException> { api.add("C", "c@x.com", "Male", 400.0, 80.0) } }
    @Test fun `add rejects negative weight`() { assertFailsWith<IllegalArgumentException> { api.add("C", "c@x.com", "Male", 180.0, -5.0) } }
    @Test fun `failed add does not consume an id`() {
        runCatching { api.add("", "c@x.com", "Male", 180.0, 80.0) }
        assertEquals(2, api.add("C", "c@x.com", "Male", 180.0, 80.0).id)
    }
    @Test fun `findById returns null for unknown id`() = assertNull(api.findById(99))
    @Test fun `findByEmail finds user`() = assertEquals(1, api.findByEmail("AOIFE@example.com")?.nextId)
    @Test fun `update changes fields`() {
        assertTrue(api.update(1, "Aoife M", "new@example.com", "Female", 169.0, 60.0))
        assertEquals(60.0, api.findById(1)?.currentWeightKg)
    }
    @Test fun `update allows keeping own email`() = assertTrue(api.update(1, "Aoife", "aoife@example.com", "Female", 168.0, 62.5))
    @Test fun `update rejects another users email`() {
        api.add("Conor", "c@x.com", "Male", 180.0, 80.0)
        assertFalse(api.update(2, "Conor", "aoife@example.com", "Male", 180.0, 80.0))
    }
    @Test fun `update unknown id returns false`() = assertFalse(api.update(99, "a", "a@b.com", "x", 170.0, 70.0))
    @Test fun `update with invalid data returns false and changes nothing`() {
        assertFalse(api.update(1, "", "aoife@example.com", "Female", 168.0, 62.5))
        assertEquals("Aoife Murphy", api.findById(1)?.name)
    }
    @Test fun `delete removes user`() { assertTrue(api.delete(1)); assertTrue(api.all().isEmpty()) }
    @Test fun `delete unknown id returns false`() = assertFalse(api.delete(99))
    @Test fun `search ignores case`() = assertEquals(1, api.search("aOiFe").size)
    @Test fun `search with no match is empty`() = assertTrue(api.search("zzz").isEmpty())
    @Test fun `filterByGender ignores case`() = assertEquals(1, api.filterByGender("female").size)
}