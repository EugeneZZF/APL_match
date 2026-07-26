package io.github.eugenezzf.data.local

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import io.github.eugenezzf.data.remote.MatchDto
import java.io.File

class LocalMatchCache(context: Context) {

    private val gson = Gson()
    private val file = File(context.filesDir, "cache.json")

    fun saveMatches(list: List<MatchDto>) {
        try {
            val json = gson.toJson(list)
            file.writeText(json)
        } catch (e: Exception) {
        }
    }

    fun getMatches(): List<MatchDto> {
        try {
            if (!file.exists()) return emptyList()
            val text = file.readText()
            if (text.isEmpty()) return emptyList()
            val type = object : TypeToken<List<MatchDto>>() {}.type
            return gson.fromJson(text, type) ?: emptyList()
        } catch (e: Exception) {
            return emptyList()
        }
    }
}
