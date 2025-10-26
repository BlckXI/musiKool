package com.example.musikool.Repositories

import android.content.Context
import com.example.musikool.API.APIClient
import com.example.musikool.DTOs.Request.Models.SongRequest
import com.example.musikool.DTOs.Response.App.Lists.SongListResponse
import com.example.musikool.DTOs.Response.App.Models.SongResponse
import com.example.musikool.Entities.Song
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SongRepository(val context: Context) {
    fun getSongs(
        include: String?,
        page: Int = 1,
        title: String? = null,
        filter: String? = null,
        genre_id: Int? = null,
        artist_id: Int? = null,
        callback: (Result<SongListResponse>) -> Unit){
        APIClient.instance(context)
            .getSongs(include = include, page, title, filter, genre_id, artist_id).enqueue(
            object : Callback<SongListResponse>{
                override fun onResponse(
                    call: Call<SongListResponse?>,
                    response: Response<SongListResponse?>
                ) {
                    if(response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body() !!))
                    }else{
                        callback(Result.failure(Exception("${response.message()}")))
                    }
                }

                override fun onFailure(
                    call: Call<SongListResponse?>,
                    t: Throwable
                ) {
                    callback(Result.failure(t))
                }

            }
        )
    }

    fun getMySongs(
        page: Int ? =null,
        include: String? = null,
        callback: (Result<SongListResponse>) -> Unit){
        APIClient.instance(context)
            .getMySongs(page, include).enqueue(
                object : Callback<SongListResponse>{
                    override fun onResponse(
                        call: Call<SongListResponse?>,
                        response: Response<SongListResponse?>
                    ) {
                        if(response.isSuccessful && response.body() != null){
                            callback(Result.success(response.body() !!))
                        }else{
                            callback(Result.failure(Exception("${response.message()}")))
                        }
                    }

                    override fun onFailure(
                        call: Call<SongListResponse?>,
                        t: Throwable
                    ) {
                        callback(Result.failure(t))
                    }

                }
            )
    }

    fun getSong(id: Int, include: String?, callback: (Result<Song>) -> Unit){
        APIClient.instance(context).getSong(id, include).enqueue(
            object : Callback<SongResponse>{
                override fun onResponse(
                    call: Call<SongResponse?>,
                    response: Response<SongResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body()!!.data))
                    }else{
                        callback(Result.failure(Exception("${response.message()}")))
                    }
                }

                override fun onFailure(
                    call: Call<SongResponse?>, t: Throwable
                ) {
                    callback(Result.failure(t))
                }

            }
        )
    }

    fun saveSong (song: SongRequest, callback: (Result<Song>) -> Unit){
        APIClient.instance(context).saveSong(song).enqueue(
            object : Callback<SongResponse>{
                override fun onResponse(
                    call: Call<SongResponse?>,
                    response: Response<SongResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body()!!.data))
                    }else{
                        callback(Result.failure(Exception("${response.message()}")))
                    }
                }

                override fun onFailure(
                    call: Call<SongResponse?>,
                    t: Throwable
                ) {
                    callback(Result.failure(t))
                }

            }
        )
    }

    fun updateSong(id: Int, request: SongRequest, callback: (Result<Song>) -> Unit){
        APIClient.instance(context).updateSong(id, request).enqueue(
            object : Callback<SongResponse>{
                override fun onResponse(
                    call: Call<SongResponse?>,
                    response: Response<SongResponse?>
                ) {
                    if (response.isSuccessful && response.body() != null){
                        callback(Result.success(response.body()!!.data))
                    }else{
                        callback(Result.failure(Exception("${response.message()}")))
                    }
                }

                override fun onFailure(
                    call: Call<SongResponse?>,
                    t: Throwable
                ) {
                    callback(Result.failure(t))
                }

            }
        )
    }

    fun deleteSong(id: Int, callback: (Result<Unit>) -> Unit){
        APIClient.instance(context).deleteSong(id).enqueue(
            object : Callback<Void>{
                override fun onResponse(
                    call: Call<Void?>,
                    response: Response<Void?>
                ) {
                    if(response.isSuccessful){
                        callback(Result.success(Unit))
                    }else{
                        callback(Result.failure(Exception("Error al eliminar la canción")))
                    }               }

                override fun onFailure(call: Call<Void?>, t: Throwable) {
                    callback(Result.failure(t))
                }

            }
        )
    }
}