package com.example.musikool.Repositories

import android.content.Context
import com.example.musikool.API.APIClient
import com.example.musikool.Entities.MusicalGenre
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SearchRepository (val context: Context) {
    fun getMusicalGenres(
        search: String? = null,
        callback: (Result<List<MusicalGenre>>) -> Unit){
        APIClient.instance(context)
            .getMusicalGenres(search).enqueue(
                object : Callback<List<MusicalGenre>>{
                    override fun onResponse(
                        call: Call<List<MusicalGenre>?>,
                        response: Response<List<MusicalGenre>?>
                    ) {
                        if(response.isSuccessful && response.body() != null){
                            callback(Result.success(response.body() !!))
                        }else{
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<List<MusicalGenre>?>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

}