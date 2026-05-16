package com.example.kavya_kanajanationalpride.data

import android.content.Context
import com.google.gson.Gson
import java.io.InputStreamReader
import java.util.Calendar

class PoemRepository(private val context: Context) {
    private val gson = Gson()
    private var poemData: PoemData? = null

    init {
        loadData()
    }

    private fun loadData() {
        try {
            val inputStream = context.assets.open("poems.json")
            val reader = InputStreamReader(inputStream)
            poemData = gson.fromJson(reader, PoemData::class.java)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun getPoemOfTheDay(): Poem? {
        val poems = poemData?.poems ?: return null
        if (poems.isEmpty()) return null
        
        // Use current date to pick a poem
        val calendar = Calendar.getInstance()
        val dayOfYear = calendar.get(Calendar.DAY_OF_YEAR)
        val index = dayOfYear % poems.size
        return poems[index]
    }

    fun getPoets(): List<Poet> {
        return poemData?.poets ?: emptyList()
    }

    fun getAllPoems(): List<Poem> {
        return poemData?.poems ?: emptyList()
    }

    fun getPoemById(id: Int): Poem? {
        return poemData?.poems?.find { it.id == id }
    }

    fun getQuizzes(): List<QuizQuestion> {
        return poemData?.quizzes ?: emptyList()
    }
}