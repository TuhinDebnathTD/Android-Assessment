package com.example.myapplication.data.model

data class User(
    val username: String,
    val name: String,
    val location: Location,
    val avatar: String,
    val social: Social,
    val statistics: Statistics
)
