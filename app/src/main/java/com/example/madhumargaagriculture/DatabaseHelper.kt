package com.example.madhumargaagriculture

import android.content.ContentValues
import android.content.Context
import android.database.Cursor
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "BeeDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        // HIVE TABLE
        db.execSQL(
            "CREATE TABLE hive(id TEXT, location TEXT)"
        )

        // INSPECTION TABLE
        db.execSQL(
            "CREATE TABLE inspection(date TEXT, condition TEXT)"
        )

        // HONEY TABLE
        db.execSQL(
            "CREATE TABLE honey(amount TEXT)"
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {

        db.execSQL("DROP TABLE IF EXISTS hive")
        db.execSQL("DROP TABLE IF EXISTS inspection")
        db.execSQL("DROP TABLE IF EXISTS honey")

        onCreate(db)
    }

    // ================= HIVE =================

    fun insertHive(
        id: String,
        location: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put("id", id)
        values.put("location", location)

        val result = db.insert(
            "hive",
            null,
            values
        )

        return result != -1L
    }

    fun getAllHives(): Cursor {

        val db = readableDatabase

        return db.rawQuery(
            "SELECT * FROM hive",
            null
        )
    }

    // ================= INSPECTION =================

    fun insertInspection(
        date: String,
        condition: String
    ): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put("date", date)
        values.put("condition", condition)

        val result = db.insert(
            "inspection",
            null,
            values
        )

        return result != -1L
    }

    fun getAllInspection(): Cursor {

        val db = readableDatabase

        return db.rawQuery(
            "SELECT * FROM inspection",
            null
        )
    }

    // ================= HONEY =================

    fun insertHoney(amount: String): Boolean {

        val db = writableDatabase

        val values = ContentValues()

        values.put("amount", amount)

        val result = db.insert(
            "honey",
            null,
            values
        )

        return result != -1L
    }

    fun getAllHoney(): Cursor {

        val db = readableDatabase

        return db.rawQuery(
            "SELECT * FROM honey",
            null
        )
    }
}