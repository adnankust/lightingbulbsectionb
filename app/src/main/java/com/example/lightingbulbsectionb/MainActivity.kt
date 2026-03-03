package com.example.lightingbulbsectionb

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var isBulbOn = false //state variable

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val imgBulb = findViewById<ImageView>(R.id.imgBulb)
        val btnToggle = findViewById<Button>(R.id.btnToggle)

        btnToggle.setOnClickListener {
            if(isBulbOn) {

                imgBulb.setImageResource(R.drawable.bulb_off)
                btnToggle.text = "Turn On"
                isBulbOn = false

            } else {
                imgBulb.setImageResource(R.drawable.bulb_on)
                btnToggle.text = "Turn Off"
                isBulbOn = true
            }
        }

    }
}