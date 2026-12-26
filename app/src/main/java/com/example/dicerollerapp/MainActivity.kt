package com.example.dicerollerapp

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val image: ImageView = findViewById(R.id.dice_iv)
        val imageTwo: ImageView = findViewById(R.id.dice_2)
        val btn: Button = findViewById(R.id.roll_btn)

        val playerScore: TextView = findViewById(R.id.playerScore)
        val computerScore: TextView = findViewById(R.id.computerScore)

        var playerPoints = 0
        var computerPoints = 0

        btn.setOnClickListener {
            val random = (1..6).random()
            val picture = when (random) {
                1 -> (R.drawable.dice_1)
                2 -> (R.drawable.dice_2)
                3 -> (R.drawable.dice_3)
                4 -> (R.drawable.dice_4)
                5 -> (R.drawable.dice_5)
                else -> (R.drawable.dice_6)
            }
            image.setImageResource(picture)


            val randomNumber = (1..6).random()

            val pictureTwo = when (randomNumber) {
                1 -> (R.drawable.dice_1)
                2 -> (R.drawable.dice_2)
                3 -> (R.drawable.dice_3)
                4 -> (R.drawable.dice_4)
                5 -> (R.drawable.dice_5)
                else -> (R.drawable.dice_6)
            }
            imageTwo.setImageResource(pictureTwo)

            if (random > randomNumber) {
                playerPoints++
            } else if (random < randomNumber) {
                computerPoints++
            }

            playerScore.text = "player Score : $playerPoints"
            computerScore.text = "Computer Score : $computerPoints"
        }


    }


}