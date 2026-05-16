package com.example.kavya_kanajanationalpride.data

data class Poem(
    val id: Int,
    val title: String,
    val content: String,
    val author: String,
    val authorId: Int,
    val bhavartha: String,
    val wordMeanings: Map<String, String>,
    val audioFileName: String? = null,
    val category: String? = null,
    val imageFileName: String? = null,
    val imageUrl: String? = null
)

data class Poet(
    val id: Int,
    val name: String,
    val years: String,
    val title: String,
    val biography: String,
    val notableWorks: List<String>,
    val imageFileName: String? = null,
    val imageUrl: String? = null
)

data class QuizQuestion(
    val id: Int,
    val question: String,
    val options: List<String>,
    val correctAnswerIndex: Int,
    val explanation: String
)

data class PoemData(
    val poets: List<Poet>,
    val poems: List<Poem>,
    val quizzes: List<QuizQuestion> = emptyList()
)
