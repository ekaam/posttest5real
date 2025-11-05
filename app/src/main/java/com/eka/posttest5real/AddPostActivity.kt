package com.eka.posttest5real

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AddPostActivity : AppCompatActivity() {
    private lateinit var edtUsername: EditText
    private lateinit var edtCaption: EditText
    private lateinit var btnAdd: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_post)

        edtUsername = findViewById(R.id.edtUsername)
        edtCaption = findViewById(R.id.edtCaption)
        btnAdd = findViewById(R.id.btnAdd)

        btnAdd.setOnClickListener {
            Toast.makeText(this, "Post ditambahkan!", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
