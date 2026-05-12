package com.example.gerardblasco_ra02_act01

import android.media.MediaPlayer
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val soundButton1 = findViewById<Button>(R.id.sound_button1)
        val soundButton2 = findViewById<Button>(R.id.sound_button2)
        val soundButton3 = findViewById<Button>(R.id.sound_button3)
        val soundButton4 = findViewById<Button>(R.id.sound_button4)

        soundButton1.setOnClickListener {
            val mediaPlayer = MediaPlayer.create(this, R.raw.faaa)
            mediaPlayer.setOnCompletionListener { it.release() }
            mediaPlayer.start()
            Log.d("PLAYING:", "Faaa")
        }

        soundButton2.setOnClickListener {
            val mediaPlayer = MediaPlayer.create(this, R.raw.bruh)
            mediaPlayer.setOnCompletionListener { it.release() }
            mediaPlayer.start()
            Log.d("PLAYING:", "Bruh")
        }

        soundButton3.setOnClickListener {
            val mediaPlayer = MediaPlayer.create(this, R.raw.old_spice)
            mediaPlayer.setOnCompletionListener { it.release() }
            mediaPlayer.start()
            Log.d("PLAYING:", "Old Spice")
        }

        soundButton4.setOnClickListener {
            val mediaPlayer = MediaPlayer.create(this, R.raw.helicopter)
            mediaPlayer.setOnCompletionListener { it.release() }
            mediaPlayer.start()
            Log.d("PLAYING:", "Helicopter")
        }
    }
}