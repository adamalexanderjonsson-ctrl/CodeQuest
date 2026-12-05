package com.codequest.app

import android.content.Context

// Stores the personal best on the device.
class ScoreRepository(context: Context) {

    private val preferences = context.getSharedPreferences(
        "codequest_scores", Context.MODE_PRIVATE
    )

    fun highScore(): Int =
        preferences.getInt("high_score", 0)

    fun record(score: Int) {
        if (score > highScore()) {
            preferences.edit()
                .putInt("high_score", score)
                .apply()
        }
    }
}
