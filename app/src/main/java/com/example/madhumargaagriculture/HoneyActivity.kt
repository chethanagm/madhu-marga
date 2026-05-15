package com.example.madhumargaagriculture

import android.database.Cursor
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class HoneyActivity : AppCompatActivity() {

    lateinit var etHoney: EditText

    lateinit var btnSave: Button
    lateinit var btnView: Button

    lateinit var tvHoney: TextView

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_honey)

        // TOOLBAR
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // BACK BUTTON
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        etHoney = findViewById(R.id.etHoney)

        btnSave = findViewById(R.id.btnSaveHoney)
        btnView = findViewById(R.id.btnViewHoney)

        tvHoney = findViewById(R.id.tvHoney)

        db = DatabaseHelper(this)

        // SAVE DATA
        btnSave.setOnClickListener {

            val honey = etHoney.text.toString()

            if (honey.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Honey Amount",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val inserted = db.insertHoney(honey)

                if (inserted) {

                    Toast.makeText(
                        this,
                        "Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    etHoney.setText("")

                } else {

                    Toast.makeText(
                        this,
                        "Error Saving",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // VIEW DATA
        btnView.setOnClickListener {

            val cursor: Cursor = db.getAllHoney()

            val data = StringBuilder()

            while (cursor.moveToNext()) {

                val honeyAmount = cursor.getString(0).toInt()

                data.append("Honey Amount: ")
                    .append(honeyAmount)
                    .append(" kg\n")

                // SMART ANALYSIS
                if (honeyAmount >= 5) {

                    data.append("Production Status: Good Honey Flow\n\n")

                } else {

                    data.append("Production Status: Low Production\n\n")
                }
            }

            tvHoney.text = data.toString()
        }
    }

    // BACK BUTTON
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}