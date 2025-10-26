package com.example.musikool.Repositories

import android.content.Context
import com.example.musikool.API.APIClient
import com.example.musikool.DTOs.Response.App.Lists.UserListResponse
import com.example.musikool.DTOs.Response.App.Models.UserResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class UserRepository (val context: Context) {
    fun getUsers(
        include: String? = null,
        page: Int = 1,
        name: String? = null,
        filter: String? = null,
        callback: (Result<UserListResponse>) -> Unit){
        APIClient.instance(context)
            .getUsers(include = include, page, name, filter).enqueue(
                object : Callback<UserListResponse>{
                    override fun onResponse(
                        call: Call<UserListResponse?>,
                        response: Response<UserListResponse?>
                    ) {
                        if(response.isSuccessful && response.body() != null){
                            callback(Result.success(response.body() !!))
                        }else{
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<UserListResponse?>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

    fun getUser(
        id: Int,
        include: String? = null,
        callback: (Result<UserResponse>) -> Unit){
        APIClient.instance(context)
            .getUser(id, include).enqueue(
                object : Callback<UserResponse>{
                    override fun onResponse(
                        call: Call<UserResponse?>,
                        response: Response<UserResponse?>
                    ) {
                        if(response.isSuccessful && response.body() != null){
                            callback(Result.success(response.body() !!))
                        }else{
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<UserResponse?>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

}