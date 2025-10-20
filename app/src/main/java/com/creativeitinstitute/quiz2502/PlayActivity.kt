package com.creativeitinstitute.quiz2502

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.creativeitinstitute.quiz2502.databinding.ActivityPlayBinding
import kotlin.collections.get

class PlayActivity : AppCompatActivity() {

    private val viewModel: PlayViewModel by viewModels()

    lateinit var binding: ActivityPlayBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityPlayBinding.inflate(layoutInflater)
        setContentView(binding.root)


        showCurrentQuestion()


        with(binding) {
            nextBtn.setOnClickListener {
                val selectedIndex = binding.radioGroupBtn.indexOfChild(
                    findViewById(
                        binding.radioGroupBtn.checkedRadioButtonId
                    )
                )
                if (selectedIndex!= -1){
                    viewModel.checkAnswer(selectedIndex)
//                    setNextQuestion()
                }else{
                    Toast.makeText(this@PlayActivity, "Please Select any option!!", Toast.LENGTH_LONG).show()
                }


            }
        }

    }

    private fun showCurrentQuestion() {
        val currentQuiz = viewModel.getCurrentQuestion()

        binding.questionTV.text = currentQuiz.question
        binding.option1.text = currentQuiz.options[0]
        binding.option2.text = currentQuiz.options[1]
        binding.option3.text = currentQuiz.options[2]
        binding.option4.text = currentQuiz.options[3]
        binding.radioGroupBtn.clearCheck()

    }

//    private fun setNextQuestion() {
//
//        val nextQuestion = viewModel.setNextQuestion()
//
//        if (nextQuestion != null){
//             showCurrentQuestion()
//        }else{
//            val resultIntent = Intent(this@PlayActivity, ResultActivity::class.java)
//            resultIntent.putExtra("score", viewModel.getScore())
//            startActivity(resultIntent)
//            finish()
//        }
//
//
//
//
//    }


}