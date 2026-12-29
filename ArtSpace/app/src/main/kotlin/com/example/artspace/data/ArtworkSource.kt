package com.example.artspace.data

import com.example.artspace.R
import com.example.artspace.model.Artwork

object ArtworkSource {

    val artworks = listOf(
        Artwork(
            imageResId = R.drawable.art_sunshine,
            titleResId = R.string.artwork1_title,
            artistResId = R.string.artwork1_artist,
            year = 2021
        ),
        Artwork(
            imageResId = R.drawable.art_night_city,
            titleResId = R.string.artwork2_title,
            artistResId = R.string.artwork2_artist,
            year = 2019
        ),
        Artwork(
            imageResId = R.drawable.art_snow_forest,
            titleResId = R.string.artwork3_title,
            artistResId = R.string.artwork3_artist,
            year = 2023
        ),
        Artwork(
            imageResId = R.drawable.art_moon,
            titleResId = R.string.artwork4_title,
            artistResId = R.string.artwork4_artist,
            year = 2018
        )
    )
}
