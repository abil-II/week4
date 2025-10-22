package com.example.week4.ui.theme

import com.example.week4.R
import com.example.week4.ui.theme.model.Game

class GameDataSource {
    fun loadRecommendedGames(): List<Game> {
        return listOf(
            Game("I Am Innocent", 4.4, true, R.drawable.game_1 ),
            Game("Blue Suit", 4.4, true, R.drawable.game_2),
            Game("Big Hunter", 4.3, true, R.drawable.game_3),
            Game("Real Duck", 4.5, true, R.drawable.game_4),
            Game("Cheating Tom 3", 10.0, true, R.drawable.game_5),
        )
    }

    fun loadNewGames(): List<Game> {
        return listOf(
            Game("C0_0K13S", 3.9, true, R.drawable.game_6),
            Game("BIG BACK", 9.9, false, R.drawable.game_8),
            Game("MEMEME", 10.0, false, R.drawable.game_7),
            Game("Pls Pay Attention", 4.5, true, R.drawable.game_9),
            Game("Cooking with Sofra", 4.6, false, R.drawable.game_10),
        )
    }

    fun loadPopularGames(): List<Game> {
        return listOf(
            Game("MooDeng", 5.0, true, R.drawable.game_11),
            Game("Supermarket Sim.", 3.2, false, R.drawable.game_12),
            Game("SARDINE pt.5", 4.9, true, R.drawable.game_13),
            Game("404 NOT FOUND", 4.7, false, R.drawable.game_14),
            Game("MiiTime", 5.0, true, R.drawable.game_15),
        )
    }
}