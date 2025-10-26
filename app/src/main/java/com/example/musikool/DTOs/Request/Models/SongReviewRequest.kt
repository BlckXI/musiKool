package com.example.musikool.DTOs.Request.Models

import java.io.Serializable

class SongReviewRequest(
    val rating : Int,
    val user_id: Int
) : Serializable {
}