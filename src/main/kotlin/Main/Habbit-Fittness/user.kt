package controllers

import models.User
import utils.Validators

abstract class UserAPI : Store<User>() {

    protected abstract val nextId: Int?

    interface Entity { val id: Int }

    /** Table: User (id, name, email, gender, height, current weight) */
    data class User(
        override val id: Int,
        var name: String,
        var email: String,
        var gender: String,
        var heightCm: Double,
        var currentWeightKg: Double
    ) : Entity
    fun add(name: String, email: String, gender: String, heightCm: Double, currentWeightKg: Double): User {
        validationError(name, email, gender, heightCm, currentWeightKg, null)
            ?.let { throw IllegalArgumentException(it) }
        val user = User(newId(), name.trim(), email.trim(), gender.trim(), heightCm, currentWeightKg)
        items.add(user)
        return user
    }

    fun update(
        id: Int, name: String, email: String, gender: String,
        heightCm: Double, currentWeightKg: Double
    ): Boolean {
        val user = findById(id) ?: return false
        if (validationError(name, email, gender, heightCm, currentWeightKg, id) != null) return false
        user.name = name.trim()
        user.email = email.trim()
        user.gender = gender.trim()
        user.heightCm = heightCm
        user.currentWeightKg = currentWeightKg
        return true
    }

    // ---- Search / filter ----
    fun search(text: String): List<UserAPI> =
        items.filter { it.name.contains(text, ignoreCase = true) }

    fun filterByGender(gender: String): List<UserAPI> =
        items.filter { it.gender.equals(gender, ignoreCase = true) }

    fun findByEmail(email: String): UserAPI? =
        items.find { it.email.equals(email.trim(), ignoreCase = true) }

    private fun validationError(
        name: String, email: String, gender: String,
        heightCm: Double, weightKg: Double, ownId: Int?
    ): String? = when {
        name.isBlank() -> "Name cannot be blank."
        !Validators.isValidEmail(email) -> "Invalid email address."
        gender.isBlank() -> "Gender cannot be blank."
        heightCm !in 50.0..272.0 -> "Height must be between 50 and 272 cm."
        weightKg !in 20.0..500.0 -> "Weight must be between 20 and 500 kg."
        items.any { it.email.equals(email.trim(), ignoreCase = true) && it.id != ownId } ->
            "That email is already in use."
        else -> null
    }
}