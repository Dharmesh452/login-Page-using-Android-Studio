package com.example.loginform

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    private lateinit var etUID: EditText
    private lateinit var etName: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnUpdate: Button
    private lateinit var btnDelete: Button
    private lateinit var btnView: Button
    private lateinit var btnBack: Button
    private lateinit var dbHelper: DBHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main2)

        etUID = findViewById(R.id.etuid)
        etName = findViewById(R.id.etname)
        etPassword = findViewById(R.id.etpassword)
        btnUpdate = findViewById(R.id.btnUpdate)
        btnDelete = findViewById(R.id.btnDelete)
        btnView = findViewById(R.id.btnView)
        btnBack = findViewById(R.id.btnBack)

        dbHelper = DBHelper(this)

        btnUpdate.setOnClickListener {
            val uid = etUID.text.toString()
            val name = etName.text.toString()
            val password = etPassword.text.toString()

            if (uid.isEmpty() || name.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = dbHelper.updateData(uid, name, password)
            if (result) {
                Toast.makeText(this, "Updated Successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "UID Not Found", Toast.LENGTH_SHORT).show()
            }
        }

        btnDelete.setOnClickListener {
            val uid = etUID.text.toString()

            if (uid.isEmpty()) {
                Toast.makeText(this, "Please enter UID", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = dbHelper.deleteData(uid)
            if (result) {
                Toast.makeText(this, "Record Deleted Successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "UID Not Found", Toast.LENGTH_SHORT).show()
            }
        }

        btnView.setOnClickListener {
            val data = dbHelper.getAllData()
            AlertDialog.Builder(this)
                .setTitle("All User Details")
                .setMessage(if (data.isEmpty()) "No data found" else data)
                .setPositiveButton("OK", null)
                .show()
        }

        btnBack.setOnClickListener {
            finish()
        }
    }
}
