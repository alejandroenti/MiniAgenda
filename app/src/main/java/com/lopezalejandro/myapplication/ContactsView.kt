package com.lopezalejandro.myapplication

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ImageView
import android.widget.ListView
import android.widget.TableLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.textfield.TextInputEditText
import java.io.FileNotFoundException
import java.io.IOException

class ContactsView: AppCompatActivity() {

    private var contacts : ArrayList<Contact> = ArrayList<Contact>()

    private lateinit var list : ListView
    private lateinit var backBtn : ImageView
    private lateinit var adapter : ArrayAdapter<Contact>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_contacts)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.contacts)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        list = findViewById<ListView>(R.id.contactsList)
        backBtn = findViewById<ImageView>(R.id.contactsBackBtn)

        loadContacts()
        printContacts()

        list.setAdapter(adapter)
        backBtn.setOnClickListener {
            passToMain()
        }
    }

    private fun loadContacts() {
        this.openFileInput("contactes.txt")

        try {
            var file = this.openFileInput("contactes.txt")
            var buffer = file.bufferedReader()
            for (line in buffer.readLines()) {
                var fields = line.split(";")
                contacts.add(Contact(fields.get(0), fields.get(1), fields.get(2), fields.get(3)))
            }

            file.close()
        }
        catch (e : FileNotFoundException) {
            showDialog("Error on getting contacts file", e.message.toString())
            passToMain()
        }
        catch (e: IOException) {
            showDialog("Error writing contact", e.message.toString())
            passToMain()
        }
    }

    private fun printContacts() {
        adapter = object : ArrayAdapter<Contact>(this,R.layout.fragment_list_view, contacts)
        {
            override fun getView(pos: Int, convertView: View?, container: ViewGroup): View {
                // getView ens construeix el layout i hi "pinta" els valors de l'element en la posició pos
                var convertView = convertView
                if (convertView == null) {
                    // inicialitzem l'element la View amb el seu layout
                    convertView = getLayoutInflater().inflate(R.layout.fragment_list_view, container, false)
                }

                convertView.findViewById<TextView>(R.id.nameFragment).text = getItem(pos)?.name
                convertView.findViewById<TextView>(R.id.surenameFragment).text = getItem(pos)?.surename
                convertView.findViewById<TextView>(R.id.phoneFragment).text = getItem(pos)?.phone
                convertView.findViewById<TextView>(R.id.emailFragment).text = getItem(pos)?.email
                return convertView
            }
        }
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

    private fun passToMain() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}