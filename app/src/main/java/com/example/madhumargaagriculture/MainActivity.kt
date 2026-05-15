package com.example.madhumargaagriculture

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var btnHive: Button? = null
    var btnInspection: Button? = null
    var btnHoney: Button? = null
    var btnFloral: Button? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnHive = findViewById<Button>(R.id.btnHive)
        btnInspection = findViewById<Button>(R.id.btnInspection)
        btnHoney = findViewById<Button>(R.id.btnHoney)
        btnFloral = findViewById<Button>(R.id.btnFloral)

        btnHive!!.setOnClickListener(View.OnClickListener { v: View? ->
            startActivity(
                Intent(
                    this@MainActivity,
                    HiveActivity::class.java
                )
            )
        })

        btnInspection!!.setOnClickListener(View.OnClickListener { v: View? ->
            startActivity(
                Intent(
                    this@MainActivity,
                    InspectionActivity::class.java
                )
            )
        })

        btnHoney!!.setOnClickListener(View.OnClickListener { v: View? ->
            startActivity(
                Intent(
                    this@MainActivity,
                    HoneyActivity::class.java
                )
            )
        })

        btnFloral!!.setOnClickListener(View.OnClickListener { v: View? ->
            startActivity(
                Intent(
                    this@MainActivity,
                    FloralActivity::class.java
                )
            )
        })
    }
}