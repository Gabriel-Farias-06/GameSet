package com.example.gameset

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class GameListFragment : Fragment() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: GameAdapter
    private var games = GameRepository.games

    private var nameAsc = true
    private var genreAsc = true

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_game_list, container, false)

        recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)
        val btnName = view.findViewById<Button>(R.id.btnSortName)
        val btnGenre = view.findViewById<Button>(R.id.btnSortGenre)

        adapter = GameAdapter(games.toMutableList())
        recyclerView.layoutManager = LinearLayoutManager(context)
        recyclerView.adapter = adapter

        btnName.setOnClickListener {
            val sorted = if (nameAsc)
                games.sortedBy { it.name }
            else
                games.sortedByDescending { it.name }

            nameAsc = !nameAsc
            btnName.text = if (nameAsc) "Nome ↑" else "Nome ↓"

            adapter.updateList(sorted)

            recyclerView.scrollToPosition(0)
        }

        btnGenre.setOnClickListener {
            val sorted = if (genreAsc)
                games.sortedBy { it.genre }
            else
                games.sortedByDescending { it.genre }

            genreAsc = !genreAsc
            btnGenre.text = if (genreAsc) "Gênero ↑" else "Gênero ↓"

            adapter.updateList(sorted)

            recyclerView.scrollToPosition(0)
        }

        return view
    }
}