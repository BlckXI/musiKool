package com.example.musikool.Adapters

import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.musikool.R

class EditableSongViewHolder (view: View) : RecyclerView.ViewHolder(view) {
    var title: TextView = view.findViewById(R.id.txtSongName)
    var genre:  TextView = view.findViewById(R.id.txtSongGenre)
    var reviews_count: TextView = view.findViewById(R.id.txtSongReviewCount)
