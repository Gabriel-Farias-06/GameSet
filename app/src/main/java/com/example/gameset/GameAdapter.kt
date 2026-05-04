package com.example.gameset

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class GameAdapter(private val games: MutableList<Game>) :
    RecyclerView.Adapter<GameAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.txtName)
        val genre: TextView = view.findViewById(R.id.txtGenre)
        val star: ImageView = view.findViewById(R.id.iconFavorite)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_game, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = games.size

    @SuppressLint("NotifyDataSetChanged")
    fun updateList(newList: List<Game>) {
        games.clear()
        games.addAll(newList)
        notifyDataSetChanged()
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val game = games[position]

        holder.name.text = game.name
        holder.genre.text = "${game.genre} - ${game.platform}"

        holder.star.setImageResource(
            if (game.isFavorite)
                android.R.drawable.btn_star_big_on
            else
                android.R.drawable.btn_star_big_off
        )

        holder.star.setOnClickListener {
            game.isFavorite = !game.isFavorite
            notifyItemChanged(position)
        }
    }
}