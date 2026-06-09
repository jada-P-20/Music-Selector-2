package com.example.musicselector2

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    val songTitles = ArrayList<String>()
    val artistNames = ArrayList<String>()
    val ratings = ArrayList<String>()
    val comments = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtSongTitle = findViewById<EditText>(R.id.edtSongTitle)
        val edtArtistName = findViewById<EditText>(R.id.edtArtistName)
        val edtRating = findViewById<EditText>(R.id.edtRating)
        val edtComment = findViewById<EditText>(R.id.edtComment)

        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnView = findViewById<Button>(R.id.btnView)
        val btnExit = findViewById<Button>(R.id.btnExit)

        btnAdd.setOnClickListener {

            val songTitle = edtSongTitle.text.toString().trim()
            val artistName = edtArtistName.text.toString().trim()
            val ratingText = edtRating.text.toString().trim()
            val comment = edtComment.text.toString().trim()

            //Error handling
            if (songTitle.isEmpty()){
                Toast.makeText(
                    this,
                    "Please enter a song title",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            if (artistName.isEmpty()){
                Toast.makeText(
                    this,
                    "Please enter an artist name",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            if (ratingText.isEmpty()){
                Toast.makeText(
                    this,
                    "Please enter a rating",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            val rating = ratingText.toIntOrNull()
            if (rating == null || rating <= 0) {
                Toast.makeText(
                    this,
                    "Rating must be greater than 0",
                    Toast.LENGTH_LONG
                ).show()
                return@setOnClickListener
            }

            // Add date to arrays
            btnAdd.setOnClickListener {

                songTitles.add("hate that i made you love me")
                artistNames.add("Ariana Grande")
                ratings.add("5")
                comments.add("Great song!")

                Toast.makeText(
                    this,
                    "Item Added",
                    Toast.LENGTH_SHORT
                ).show()
            }

            btnView.setOnClickListener {
                startActivity(
                    Intent(this, MainActivity2::class.java)
                )
            }
            btnExit.setOnClickListener {
                finishAffinity()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    companion object {
        val artistNames: String
            get() {
                TODO()
            }
        val Ratings: String
            get() {
                TODO()
            }
        val comments: String
            get() {
                TODO()
            }
        val songTitles: Any
            get() {
                TODO()
            }
    }


}