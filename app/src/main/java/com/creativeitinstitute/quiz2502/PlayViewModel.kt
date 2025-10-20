package com.creativeitinstitute.quiz2502

import androidx.lifecycle.ViewModel

class PlayViewModel : ViewModel() {
   private val quizList = LocalDataSource.questions
    var currentIndex = 0
    private var score = 0


    fun getCurrentQuestion(): Quiz{

        return quizList[currentIndex]

    }

    fun setNextQuestion(): Quiz?{
        currentIndex++

        return if (currentIndex < quizList.size){
             quizList[currentIndex]
        }else{
            null
        }

    }

    fun checkAnswer(selectedIndex:Int){
        val currentQuiz = quizList[currentIndex]

        if (selectedIndex == currentQuiz.correctAnswerIndex){
            score+=2
        }else{
            score--
        }

    }

    fun getScore(): Int {
        return score
    }


}