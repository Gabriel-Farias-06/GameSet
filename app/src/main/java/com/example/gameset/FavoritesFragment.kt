package com.example.gameset

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

open class FavoritesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_favorites, container, false)

        val recycler = view.findViewById<RecyclerView>(R.id.recyclerFavorites)

        val favoritos = GameRepository.games.filter { it.isFavorite }

        recycler.layoutManager = LinearLayoutManager(context)
        recycler.adapter = GameAdapter(favoritos as MutableList<Game>)

        return view
    }
}