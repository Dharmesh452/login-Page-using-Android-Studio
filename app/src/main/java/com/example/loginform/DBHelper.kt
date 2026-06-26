package com.example.loginform

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DBHelper(context: Context) :
    SQLiteOpenHelper(context, "UserDB", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE users(" +
                    "uid TEXT PRIMARY KEY," +
                    "name TEXT," +
                    "password TEXT)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS users")
        onCreate(db)
    }

    fun insertData(name: String, password: String, uid: String): Boolean {
        val db = writableDatabase
        val values = ContentValues()
        values.put("uid", uid)
        values.put("name", name)
        values.put("password", password)

        val result = db.insert("users", null, values)
        return result != -1L
    }

    fun checkUser(uid: String, password: String): Boolean {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM users WHERE uid=? AND password=?",
            arrayOf(uid, password)
        )
        val exists = cursor.count > 0
        cursor.close()
        return exists
    }

    fun getData(): String {
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM users", null)
        var data = ""
        while (cursor.moveToNext()) {
            data += "UID: ${cursor.getString(0)}\n" +
                    "Name: ${cursor.getString(1)}\n" +
                    "Password: ${cursor.getString(2)}\n\n"
        }
        cursor.close()
        return data
    }

    fun updateData(uid: String, name: String, password: String): Boolean {
        val db = this.writableDatabase
        val values = ContentValues()
        values.put("name", name)
        values.put("password", password)

        val result = db.update(
            "users",
            values,
            "uid=?",
            arrayOf(uid)
        )
        return result > 0
    }

    fun deleteData(uid: String): Boolean {
        val db = this.writableDatabase
        val result = db.delete(
            "users",
            "uid=?",
            arrayOf(uid)
        )
        return result > 0
    }

    fun getAllData(): String {
        return getData()
    }
}