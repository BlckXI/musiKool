package com.example.musikool.Repositories

import android.content.Context
import com.example.musikool.API.APIClient
import com.example.musikool.DTOs.Request.Models.FavoriteRequest
import com.example.musikool.DTOs.Response.App.Lists.FavoriteListResponse
import com.example.musikool.DTOs.Response.App.Models.FavoriteIdResponse
import com.example.musikool.DTOs.Response.App.Models.FavoriteResponse
import com.example.musikool.Entities.Favorite
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class FavoriteRepository(val context: Context) {

    fun getFavorites(
        userId: Int,
        page: Int? = 1,
        model: String,
        callback: (Result<FavoriteListResponse>) -> Unit
    ) {
        APIClient.instance(context)
            .getFavorites(userId, page, model).enqueue(
                object : Callback<FavoriteListResponse> {
                    override fun onResponse(
                        call: Call<FavoriteListResponse?>,
                        response: Response<FavoriteListResponse?>
                    ) {
                        if (response.isSuccessful && response.body() != null) {
                            callback(Result.success(response.body()!!))
                        } else {
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<FavoriteListResponse?>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

    fun getIds(
        userId: Int,
        model: String,
        callback: (Result<FavoriteIdResponse>) -> Unit
    ) {
        APIClient.instance(context)
            .getFavoriteIds(userId, model).enqueue(
                object : Callback<FavoriteIdResponse> {
                    override fun onResponse(
                        call: Call<FavoriteIdResponse>,
                        response: Response<FavoriteIdResponse>
                    ) {
                        if (response.isSuccessful && response.body() != null) {
                            callback(Result.success(response.body()!!))
                        } else {
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<FavoriteIdResponse>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

    fun saveFavorite(
        userId: Int,
        request: FavoriteRequest,
        callback: (Result<Favorite>) -> Unit
    ) {
        APIClient.instance(context)
            .saveFavorite(userId, request).enqueue(
                object : Callback<Favorite> {
                    override fun onResponse(
                        call: Call<Favorite>,
                        response: Response<Favorite>
                    ) {
                        if (response.isSuccessful && response.body() != null) {
                            callback(Result.success(response.body()!!))
                        } else {
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<Favorite>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

    fun deleteFavorite(
        userId: Int,
        favoriteId: Int,
        callback: (Result<Unit>) -> Unit
    ) {
        APIClient.instance(context)
            .deleteFavorite(userId, favoriteId).enqueue(
                object : Callback<Void> {
                    override fun onResponse(
                        call: Call<Void>,
                        response: Response<Void>
                    ) {
                        if (response.isSuccessful) {
                            callback(Result.success(Unit))
                        } else {
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<Void>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }
}