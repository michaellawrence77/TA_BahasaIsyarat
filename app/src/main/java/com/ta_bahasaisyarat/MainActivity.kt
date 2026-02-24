package com.ta_bahasaisyarat

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnHuruf = findViewById<Button>(R.id.btnHuruf)
        val btnAngka = findViewById<Button>(R.id.btnAngka)
        val btnCamera = findViewById<Button>(R.id.btnCamera)

        btnHuruf.setOnClickListener {
            startActivity(Intent(this, HurufActivity::class.java))
        }

        btnAngka.setOnClickListener {
            startActivity(Intent(this, AngkaActivity::class.java))
        }

        btnCamera.setOnClickListener {
            startActivity(Intent(this, CameraActivity::class.java))
        }
    }
}