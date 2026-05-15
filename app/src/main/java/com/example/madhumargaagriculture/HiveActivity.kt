package com.example.madhumargaagriculture

import android.database.Cursor
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class HiveActivity : AppCompatActivity() {

    lateinit var etHiveId: EditText
    lateinit var etLocation: EditText

    lateinit var btnSave: Button
    lateinit var btnView: Button

    lateinit var tvResult: TextView

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_hive)

        // TOOLBAR
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // BACK BUTTON
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        etHiveId = findViewById(R.id.etHiveId)
        etLocation = findViewById(R.id.etLocation)

        btnSave = findViewById(R.id.btnSaveHive)
        btnView = findViewById(R.id.btnViewHive)

        tvResult = findViewById(R.id.tvResult)

        db = DatabaseHelper(this)

        // SAVE
        btnSave.setOnClickListener {

            val id = etHiveId.text.toString()
            val location = etLocation.text.toString()

            if (id.isEmpty() || location.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter all details",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val inserted = db.insertHive(id, location)

                if (inserted) {

                    Toast.makeText(
                        this,
                        "Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    etHiveId.setText("")
                    etLocation.setText("")

                } else {

                    Toast.makeText(
                        this,
                        "Error Saving",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        // VIEW
        btnView.setOnClickListener {

            val cursor: Cursor = db.getAllHives()

            val data = StringBuilder()

            while (cursor.moveToNext()) {

                data.append("Hive ID: ")
                    .append(cursor.getString(0))
                    .append("\n")

                data.append("Location: ")
                    .append(cursor.getString(1))
                    .append("\n\n")
            }

            tvResult.text = data.toString()
        }
    }

    // BACK BUTTON ACTION
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}