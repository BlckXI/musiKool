package com.example.musikool.Repositories

import android.content.Context
import com.example.musikool.API.APIClient
import com.example.musikool.DTOs.Request.Auth.LoginRequest
import com.example.musikool.DTOs.Request.Auth.RegisterRequest
import com.example.musikool.DTOs.Response.Auth.LoginResponse
import com.example.musikool.DTOs.Response.Auth.LogoutResponse
import com.example.musikool.DTOs.Response.Auth.RegisterResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AuthRepository(val context: Context) {
    fun login(request: LoginRequest, callback:(Result<LoginResponse>) -> Unit){
        APIClient.instance(context).login(request).enqueue(
            object : Callback<LoginResponse>{
                override fun onResponse(
                    call: Call<LoginResponse?>,
                    response: Response<LoginResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body() !!))
                    }else{
                        callback(Result.failure(Exception("Error: ${response.code()}")))
                    }
                }

                override fun onFailure(
                    call: Call<LoginResponse?>,
                    t: Throwable
                ) {
                   callback(Result.failure(t))
                }

            }
        )
    }

    fun register(request: RegisterRequest, callback:(Result<RegisterResponse>) -> Unit){
        APIClient.instance(context).register(request).enqueue(
            object : Callback<RegisterResponse>{
                override fun onResponse(
                    call: Call<RegisterResponse?>,
                    response: Response<RegisterResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body() !!))
                    }else{
                        callback(Result.failure(Exception("${response.message()}")))
                    }
                }

                override fun onFailure(
                    call: Call<RegisterResponse?>,
                    t: Throwable
                ) {
                    callback(Result.failure(t))
                }

            }
        )
    }

    fun logout( callback:(Result<LogoutResponse>) -> Unit){
        APIClient.instance(context).logout().enqueue(
            object : Callback<LogoutResponse>{
                override fun onResponse(
                    call: Call<LogoutResponse?>,
                    response: Response<LogoutResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body() !!))
                    }else{
                        callback(Result.failure(Exception("Error: ${response.code()}")))
                    }
                }

                override fun onFailure(
                    call: Call<LogoutResponse?>,
                    t: Throwable
                ) {
                    callback(Result.failure(t))
                }

            }
        )
    }
}