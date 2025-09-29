package com.example.myapplication

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import android.view.View
import android.widget.FrameLayout
import android.widget.LinearLayout


class MainActivity : AppCompatActivity() {
    private var isTshirtOn = false
    private var isPantsOn = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val tshirtSelector: ImageView = findViewById(R.id.tshirt_selector)
        val pantsSelector: ImageView = findViewById(R.id.pants_selector)
        val mannequinTopClothes: ImageView = findViewById(R.id.mannequin_top_clothes)
        val mannequinBottomClothes: ImageView = findViewById(R.id.mannequin_bottom_clothes)

        tshirtSelector.setOnClickListener {
            if (isTshirtOn) {
                mannequinTopClothes.setImageDrawable(null)
            } else {
                mannequinTopClothes.setImageResource(R.drawable.tshirt)
            }
            isTshirtOn = !isTshirtOn
        }

        pantsSelector.setOnClickListener {
            if (isPantsOn) {
                mannequinBottomClothes.setImageDrawable(null)
            } else {
                mannequinBottomClothes.setImageResource(R.drawable.pants)
            }
            isPantsOn = !isPantsOn
        }

    }
}