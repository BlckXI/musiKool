package com.example.musikool.Repositories

import android.content.Context
import com.example.musikool.API.APIClient
import com.example.musikool.DTOs.Response.App.Lists.ChordListResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class ChordRepository(val context: Context) {
    fun getChords(
        chord_name: String? = null,
        filter: String? = null,
        page: Int = 1,
        callback: (Result<ChordListResponse>) -> Unit){
        APIClient.instance(context)
            .getChords(chord_name, filter, page).enqueue(
                object : Callback<ChordListResponse>{
                    override fun onResponse(
                        call: Call<ChordListResponse?>,
                        response: Response<ChordListResponse?>
                    ) {
                        if(response.isSuccessful && response.body() != null){
                            callback(Result.success(response.body() !!))
                        }else{
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<ChordListResponse?>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

}