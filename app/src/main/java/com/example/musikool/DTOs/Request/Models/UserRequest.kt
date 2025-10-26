package com.example.musikool.DTOs.Request.Models

import java.io.Serializable

class UserRequest (
    val name: String,
    val email: String,
    val password: String,
    val color: String
) : Serializable{
}