package com.example.musikool.Adapters

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.example.musikool.API.SecureStorage
import com.example.musikool.DTOs.Request.Models.FavoriteRequest
import com.example.musikool.DTOs.Response.Auth.LoginResponse
import com.example.musikool.Entities.Song
import com.example.musikool.R
import com.example.musikool.Repositories.FavoriteRepository

class EditableSongAdapter (
    var songList: List<Song>,
    val context: Context
) : RecyclerView.Adapter<EditableSongViewHolder>() {

    private val loginResponse = SecureStorage.getObject(context, "Token", LoginResponse::class.java)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EditableSongViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_editable_song, parent, false)
        return EditableSongViewHolder(view)
    }

    override fun onBindViewHolder(holder: EditableSongViewHolder, position: Int) {
        val song = songList[position]

        holder.title.text = song.title ?: "Sin título"
        holder.genre.text = song.musical_genre?.name ?: "Género desconocido"
        holder.user.text = song.user?.name ?: "Artista desconocido"
        holder.reviews_count.text = if(song.reviews_count == 1) "1 reseña" else "${song.reviews_count ?: 0} reseñas"



        if (loginResponse == null || loginResponse.token.isEmpty()) {
            holder.isFavorite.visibility = View.GONE
        } else {
            if (areFavoritesLoaded) {
                holder.isFavorite.visibility = View.VISIBLE
                val isFavorite = favoriteItemIds.contains(song.id)
                holder.isFavorite.isSelected = isFavorite
                holder.isFavorite.isEnabled = true
            } else {
                holder.isFavorite.visibility = View.INVISIBLE
                holder.isFavorite.isEnabled = false
            }
        }

        holder.itemView.setOnClickListener {
            val bundle = Bundle().apply {
                putInt("song_id", song.id)
                putString("song_title", song.title)
            }
            val navController = Navigation.findNavController(it)
            navController.navigate(R.id.nav_songs_details, bundle)
        }
    }




    override fun getItemCount(): Int = songList.size


}