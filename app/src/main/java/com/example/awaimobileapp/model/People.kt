package com.example.awaimobileapp.model

data class Person(
    val id: Long,
    val name: String,
    val relationship: Relationship,
    val phone: String,
    val appointedByOt: Boolean
)