package com.example.taisokogarden

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ProgressBar
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.taisokogarden.AboutActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val signIn=findViewById<Button>(R.id.signin)
        signIn.setOnClickListener {
            val signInintent = Intent(applicationContext, Signin::class.java)
            startActivity(signInintent)
        }

        val signUp=findViewById<Button>(R.id.signup)
        signUp.setOnClickListener {
            val signUpintent= Intent(applicationContext, Signup::class.java)
            startActivity(signUpintent)
        }

        val aboutBtn=findViewById<Button>(R.id.about)
        aboutBtn.setOnClickListener {
            val intent= Intent(applicationContext, AboutActivity::class.java)
            startActivity(intent)
        }
        val tapBtn=findViewById<Button>(R.id.tap_speak_btn)
        tapBtn.setOnClickListener {
            val intent= Intent(applicationContext, SpeechToText::class.java)
            startActivity(intent)
        }

//        find views
        val progressBar=findViewById<ProgressBar>(R.id.progressbar)
        val recyclerView=findViewById<RecyclerView>(R.id.recyclerview)

//        define url
        val url="https://mwaniki.alwaysdata.net//api/get_product_details"

//        we need to access loadproduct function from ApiHelper
//        object helper from apihelper
        val helper= ApiHelper(applicationContext)
        helper.loadProducts(url,recyclerView,progressBar)
        }
    }
