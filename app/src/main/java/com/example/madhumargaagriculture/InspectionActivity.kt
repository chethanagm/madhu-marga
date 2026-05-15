package com.example.madhumargaagriculture

import android.database.Cursor
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class InspectionActivity : AppCompatActivity() {

    lateinit var etDate: EditText
    lateinit var spQueen: Spinner

    lateinit var btnSave: Button
    lateinit var btnView: Button

    lateinit var tvInspection: TextView

    lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inspection)

        // TOOLBAR
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        // BACK BUTTON
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        etDate = findViewById(R.id.etDate)
        spQueen = findViewById(R.id.spQueen)

        btnSave = findViewById(R.id.btnSaveInspection)
        btnView = findViewById(R.id.btnViewInspection)

        tvInspection = findViewById(R.id.tvInspection)

        db = DatabaseHelper(this)

        // DROPDOWN OPTIONS
        val queenStatus = arrayOf(
            "Queen Present",
            "Queen Not Present"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            queenStatus
        )

        spQueen.adapter = adapter

        // SAVE DATA
        btnSave.setOnClickListener {

            val date = etDate.text.toString()
            val condition = spQueen.selectedItem.toString()

            if (date.isEmpty()) {

                Toast.makeText(
                    this,
                    "Enter Date",
                    Toast.LENGTH_SHORT
                ).show()

            } else {

                val inserted = db.insertInspection(date, condition)

                if (inserted) {

                    Toast.makeText(
                        this,
                        "Saved Successfully",
                        Toast.LENGTH_SHORT
                    ).show()

                    etDate.setText("")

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

            val cursor: Cursor = db.getAllInspection()

            val data = StringBuilder()

            while (cursor.moveToNext()) {

                val date = cursor.getString(0)
                val status = cursor.getString(1)

                data.append("Date: ")
                    .append(date)
                    .append("\n")

                data.append("Queen Status: ")
                    .append(status)
                    .append("\n")

                // SMART ANALYSIS
                if (status == "Queen Present") {

                    data.append("Hive Condition: Healthy\n")
                    data.append("Bee Activity: Good\n")
                    data.append("Honey Flow: Healthy\n\n")

                } else {

                    data.append("Hive Condition: Weak\n")
                    data.append("Bee Activity: Low\n")
                    data.append("Honey Flow: Reduced\n\n")
                }
            }

            tvInspection.text = data.toString()
        }
    }

    // BACK BUTTON
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}