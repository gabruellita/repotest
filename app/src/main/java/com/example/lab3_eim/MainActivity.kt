package com.example.lab3_eim

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat


class MainActivity : AppCompatActivity(), View.OnClickListener {

    private lateinit var phoneNo: EditText
    private lateinit var btnDelete: ImageButton
    private lateinit var btnCall: ImageButton
    private lateinit var btnDecline: ImageButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_phone_dialer)

        // Referințe la view-uri
        phoneNo = findViewById(R.id.editText)
        btnDelete = findViewById(R.id.imageBtn)
        btnCall = findViewById(R.id.imageBtn2)
        btnDecline = findViewById(R.id.imageBtn3)

        // Setează listener pentru toate butoanele din grid (0-9, *, #)
        val buttons = listOf(
            R.id.btn00, R.id.btn01, R.id.btn02,
            R.id.btn10, R.id.btn11, R.id.btn12,
            R.id.btn20, R.id.btn21, R.id.btn22,
            R.id.btn30, R.id.btn31, R.id.btn32
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener(this)
        }

        // Listener pentru butonul de ștergere
        btnDelete.setOnClickListener {
            val text = phoneNo.text.toString()
            if (text.isNotEmpty()) {
                phoneNo.setText(text.dropLast(1))
            }
        }
        // Când se apasă pe "Call" → deschide aplicația de apelare
        btnCall.setOnClickListener {
            val number = phoneNo.text.toString().trim()
            if (number.isNotEmpty()) {
                ActivityCompat.requestPermissions(this@MainActivity, arrayOf(android.Manifest.permission.CALL_PHONE), 1)
                val intent = Intent(Intent.ACTION_CALL, Uri.parse("tel:" + phoneNo!!.text.toString()))
                startActivity(intent)
            }
        }

        // Când se apasă pe "Decline" → închide aplicația
        btnDecline.setOnClickListener {
            finishAffinity() // închide complet aplicația
        }
    }

    override fun onClick(v: View?) {
        if (v is Button) {
            val value = v.text.toString()
            phoneNo.append(value)
        }
    }

}