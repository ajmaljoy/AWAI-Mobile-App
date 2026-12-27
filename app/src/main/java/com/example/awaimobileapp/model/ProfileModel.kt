package com.example.awaimobileapp.model

import android.content.Context

data class ChildInfo(
    val name: String,
    val dateOfBirth: String,
    val address: String
)

data class GuardianInfo(
    val mother: String,
    val father: String
)

class ProfileModel private constructor(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun getChild(): ChildInfo {
        return ChildInfo(
            name = prefs.getString(KEY_CHILD_NAME, "") ?: "",
            dateOfBirth = prefs.getString(KEY_CHILD_DOB, "") ?: "",
            address = prefs.getString(KEY_CHILD_ADDRESS, "") ?: ""
        )
    }

    fun saveChild(child: ChildInfo) {
        prefs.edit()
            .putString(KEY_CHILD_NAME, child.name)
            .putString(KEY_CHILD_DOB, child.dateOfBirth)
            .putString(KEY_CHILD_ADDRESS, child.address)
            .apply()
    }

    fun getGuardians(): GuardianInfo {
        return GuardianInfo(
            mother = prefs.getString(KEY_MOTHER, "") ?: "",
            father = prefs.getString(KEY_FATHER, "") ?: ""
        )
    }

    fun saveGuardians(guardians: GuardianInfo) {
        prefs.edit()
            .putString(KEY_MOTHER, guardians.mother)
            .putString(KEY_FATHER, guardians.father)
            .apply()
    }

    companion object {
        private const val PREFS_NAME = "awai_profile"
        private const val KEY_CHILD_NAME = "child_name"
        private const val KEY_CHILD_DOB = "child_dob"
        private const val KEY_CHILD_ADDRESS = "child_address"
        private const val KEY_MOTHER = "mother"
        private const val KEY_FATHER = "father"

        @Volatile
        private var instance: ProfileModel? = null

        fun get(context: Context): ProfileModel {
            return instance ?: synchronized(this) {
                instance ?: ProfileModel(context.applicationContext).also { instance = it }
            }
        }
    }
}