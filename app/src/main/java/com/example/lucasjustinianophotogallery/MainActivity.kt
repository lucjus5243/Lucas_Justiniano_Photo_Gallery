package com.example.lucasjustinianophotogallery

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

// Lucas Justiniano
// PA Photo Gallery
// June 2026
class MainActivity : AppCompatActivity() {

    private lateinit var largeImage: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        title = "My Photo Gallery"

        largeImage = findViewById(R.id.largeImage)

        findViewById<ImageView>(R.id.img1).setOnClickListener {
            largeImage.setImageResource(R.drawable.photo1)
        }

        findViewById<ImageView>(R.id.img2).setOnClickListener {
            largeImage.setImageResource(R.drawable.photo2)
        }

        findViewById<ImageView>(R.id.img3).setOnClickListener {
            largeImage.setImageResource(R.drawable.photo3)
        }

        findViewById<ImageView>(R.id.img4).setOnClickListener {
            largeImage.setImageResource(R.drawable.photo4)
        }

        findViewById<ImageView>(R.id.img5).setOnClickListener {
            largeImage.setImageResource(R.drawable.photo5)
        }

        findViewById<ImageView>(R.id.img6).setOnClickListener {
            largeImage.setImageResource(R.drawable.photo6)
        }
    }
}