package com.example.musicselector2

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity2 : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main2)

        val txtResults = findViewById<TextView>(R.id.txtResults)
        val btnDisplay = findViewById<Button>(R.id.btnDisplayAll)
        val btnRating = findViewById<Button>(R.id.btnRating)
        val btnBack = findViewById<Button>(R.id.btnBack)

        // Display Music list
        btnDisplay.setOnClickListener {
            if (MainActivity.songTitles.isEmpty()){
                txtResults.text =
                    "No music list items have been added yet"
                return@setOnClickListener
            }

            var output = ""
            for (i in MainActivity.songTitles.indices) {
                output +=
                    "SongTitle: ${MainActivity.songTitles[i]}\n"
                    "ArtistName: ${MainActivity.artistNames[i]}\n" +
                    "Rating: ${MainActivity.Ratings[i]}\n"
                    "Comments: ${MainActivity.comments[i]}\n\n"
            }

            txtResults.text = output
        }

        btnRating.setOnClickListener {
            var output = ""
            for (i in MainActivity.songTitles.indices) {
                if (MainActivity.Ratings[i] >= 5.toChar()) {
                    output += "${MainActivity.songTitles[i]}\n"
                }
            }

            if (output.isEmpty()) {
                txtResults.text =
                    "No items have a quantity of 2 or more."
            } else {

                txtResults.text = output
            }

            btnBack.setOnClickListener {
                finish()
            }


        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}