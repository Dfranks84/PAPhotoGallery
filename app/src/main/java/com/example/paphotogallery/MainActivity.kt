package com.example.paphotogallery

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.ImageView
import androidx.appcompat.widget.Toolbar

// Dennis Franks Jr.
// PA Photo Gallery
// December 5, 2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        toolbar.setLogo(R.drawable.gallery_logo)

        setPhoto(R.id.photo1, R.drawable.great_wall, R.string.great_wall)
        setPhoto(R.id.photo2, R.drawable.petra, R.string.petra)
        setPhoto(R.id.photo3, R.drawable.christ_redeemer, R.string.christ_redeemer)
        setPhoto(R.id.photo4, R.drawable.machu_picchu, R.string.machu_picchu)
        setPhoto(R.id.photo5, R.drawable.chichen_itza, R.string.chichen_itza)
        setPhoto(R.id.photo6, R.drawable.colosseum, R.string.colosseum)
    }

    private fun setPhoto(viewId: Int, imageId: Int, titleId: Int) {
        findViewById<ImageView>(viewId).setOnClickListener {
            val intent = Intent(this, PhotoActivity::class.java)
            intent.putExtra("imageId", imageId)
            intent.putExtra("titleId", titleId)
            startActivity(intent)
        }
    }
}
