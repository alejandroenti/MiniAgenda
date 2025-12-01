package com.lopezalejandro.myapplication

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import java.io.FileNotFoundException
import java.io.IOException

class MainActivity : AppCompatActivity() {

    private lateinit var name : TextInputEditText
    private lateinit var surenames : TextInputEditText
    private lateinit var phoneNumber : TextInputEditText
    private lateinit var email : TextInputEditText
    private lateinit var btnSave : Button
    private lateinit var btnContacts : Button


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        name = findViewById<TextInputEditText>(R.id.mainNameInput)
        surenames = findViewById<TextInputEditText>(R.id.mainSurenamesInput)
        phoneNumber = findViewById<TextInputEditText>(R.id.mainPhoneInput)
        email = findViewById<TextInputEditText>(R.id.mainEmailInput)
        btnSave = findViewById<Button>(R.id.mainBtn)
        btnContacts = findViewById<Button>(R.id.mainBtnContacts)

        btnSave.setOnClickListener {
            saveContact()
        }

        btnContacts.setOnClickListener {
            passToContacts()
        }
    }

    private fun saveContact() {
        var nameInput = name.text.toString()
        var sureNameInput = surenames.text.toString()
        var phoneNumberInput = phoneNumber.text.toString()
        var emailInput = email.text.toString()

        if (nameInput.isEmpty() || sureNameInput.isEmpty() || phoneNumberInput.isEmpty() || emailInput.isEmpty()) {
            showDialog("Error on data inserted!", "All fields must be completed in order to save a contact")
            return
        }

        try {
            var file = this.openFileOutput("contactes.txt", MODE_APPEND)
            var line = nameInput + ";" + sureNameInput + ";" + phoneNumberInput + ";" + emailInput + "\n"
            file.write(line.toByteArray())
            file.close()
        }
        catch (e : FileNotFoundException) {
            showDialog("Error on getting contacts file", e.message.toString())
        }
        catch (e: IOException) {
            showDialog("Error writing contact", e.message.toString())
        }

        Toast.makeText(this, "Contact saves succesfully!", Toast.LENGTH_LONG).show()

        name.setText("")
        surenames.setText("")
        phoneNumber.setText("")
        email.setText("")
    }

    private fun showDialog(title : String, message : String) {
        val builder: AlertDialog.Builder = AlertDialog.Builder(this)
        builder
            .setTitle(title)
            .setPositiveButton("Close dialog") { dialog, which ->
                dialog.dismiss()
            }
            .setMessage(message)

        val alert: AlertDialog = builder.create()
        alert.show()
    }

    private fun passToContacts() {
        val intent = Intent(this, ContactsView::class.java)
        startActivity(intent)
        finish()
    }
}