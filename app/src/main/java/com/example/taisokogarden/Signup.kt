package com.example.taisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.loopj.android.http.RequestParams

class Signup : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_signup)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
//        findviews by their id's
        val username=findViewById<EditText>(R.id.username)
        val email=findViewById<EditText>(R.id.email)
        val phone=findViewById<EditText>(R.id.phone)
        val password=findViewById<EditText>(R.id.password)
        val signupBtn=findViewById<Button>(R.id.signup_btn)
        signupBtn.setOnClickListener {

//            check empty
            if(username.text.isEmpty()|| email.text.isEmpty()||password.text.isEmpty()){
                Toast.makeText(this,"All fields are required",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }
            val api="https://mwaniki.alwaysdata.net//api/signup"
            val data= RequestParams()
            data.put("username",username.text.toString())
            data.put("email",email.text.toString())
            data.put("phone",phone.text.toString())
            data.put("password",password.text.toString())
//            helper objects instance from the api helper class
            val helper= ApiHelper(applicationContext)
            helper.post(api,data)

        }

    }
}