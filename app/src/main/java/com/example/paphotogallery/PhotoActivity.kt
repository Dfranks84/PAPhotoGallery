package com.example.paphotogallery

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.widget.Toolbar

// Dennis Franks Jr.
// PA Photo Gallery
// December 5, 2026
class PhotoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_photo)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        toolbar.setLogo(R.drawable.gallery_logo)

        val imageId = intent.getIntExtra("imageId", R.drawable.great_wall)
        val titleId = intent.getIntExtra("titleId", R.string.great_wall)
        val photo = findViewById<ImageView>(R.id.largePhoto)
        photo.setImageResource(imageId)
        photo.contentDescription = getString(titleId)
        findViewById<TextView>(R.id.photoTitle).setText(titleId)
        findViewById<Button>(R.id.backButton).setOnClickListener { finish() }
    }
}
