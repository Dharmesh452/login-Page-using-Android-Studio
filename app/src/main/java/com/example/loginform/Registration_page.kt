package com.example.loginform

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Registration_page : AppCompatActivity() {

    private lateinit var etRegName: EditText
    private lateinit var etRegUID: EditText
    private lateinit var etRegPassword: EditText
    private lateinit var btnRegister: Button
    private lateinit var tvBackToLogin: TextView
    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registration_page)

        etRegName = findViewById(R.id.etRegName)
        etRegUID = findViewById(R.id.etRegUID)
        etRegPassword = findViewById(R.id.etRegPassword)
        btnRegister = findViewById(R.id.btnRegister)
        tvBackToLogin = findViewById(R.id.tvBackToLogin)

        dbHelper = DBHelper(this)

        btnRegister.setOnClickListener {
            val name = etRegName.text.toString()
            val uid = etRegUID.text.toString()
            val password = etRegPassword.text.toString()

            if (name.isEmpty() || uid.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val success = dbHelper.insertData(name, password, uid)
            if (success) {
                Toast.makeText(this, "Registration Successful", Toast.LENGTH_SHORT).show()
                finish() // Go back to Login
            } else {
                Toast.makeText(this, "Registration Failed or User already exists", Toast.LENGTH_SHORT).show()
            }
        }

        tvBackToLogin.setOnClickListener {
            finish()
        }
    }
}
