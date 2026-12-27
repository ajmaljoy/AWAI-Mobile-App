package com.example.awaimobileapp.model

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class PeopleModel private constructor(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
    private val people = mutableListOf<Person>()
    private val listeners = mutableListOf<(List<Person>) -> Unit>()

    init {
        load()
    }

    fun getAll(): List<Person> = people.toList()

    fun getById(id: Long): Person? = people.firstOrNull { it.id == id }

    fun add(name: String, relationship: Relationship, phone: String, appointedByOt: Boolean) {
        val nextId = (people.maxOfOrNull { it.id } ?: 0L) + 1L
        people.add(Person(nextId, name, relationship, phone, appointedByOt))
        persistAndNotify()
    }

    fun update(person: Person) {
        val index = people.indexOfFirst { it.id == person.id }
        if (index >= 0) {
            people[index] = person
            persistAndNotify()
        }
    }

    fun remove(id: Long) {
        if (people.removeAll { it.id == id }) {
            persistAndNotify()
        }
    }

    fun addListener(listener: (List<Person>) -> Unit) {
        listeners.add(listener)
    }

    fun removeListener(listener: (List<Person>) -> Unit) {
        listeners.remove(listener)
    }

    private fun persistAndNotify() {
        save()
        val snapshot = getAll()
        listeners.toList().forEach { it(snapshot) }
    }

    private fun save() {
        val array = JSONArray()
        people.forEach { person ->
            array.put(
                JSONObject().apply {
                    put("id", person.id)
                    put("name", person.name)
                    put("relationship", person.relationship.name)
                    put("phone", person.phone)
                    put("ot", person.appointedByOt)
                }
            )
        }
        prefs.edit().putString(KEY_PEOPLE, array.toString()).apply()
    }

    private fun load() {
        val raw = prefs.getString(KEY_PEOPLE, null) ?: return
        runCatching {
            val array = JSONArray(raw)
            for (i in 0 until array.length()) {
                val item = array.getJSONObject(i)
                val relationship = runCatching {
                    Relationship.valueOf(item.getString("relationship"))
                }.getOrDefault(Relationship.OTHER)
                people.add(
                    Person(
                        id = item.getLong("id"),
                        name = item.getString("name"),
                        relationship = relationship,
                        phone = item.getString("phone"),
                        appointedByOt = item.optBoolean("ot", false)
                    )
                )
            }
        }
    }

    companion object {
        private const val PREFS_NAME = "awai_people"
        private const val KEY_PEOPLE = "people_json"

        @Volatile
        private var instance: PeopleModel? = null

        fun get(context: Context): PeopleModel {
            return instance ?: synchronized(this) {
                instance ?: PeopleModel(context.applicationContext).also { instance = it }
            }
        }
    }
}