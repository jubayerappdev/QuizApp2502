package com.creativeitinstitute.quiz2502

data class Quiz(
    val question : String,
    val options: List<String>,
    val correctAnswerIndex:Int
)
