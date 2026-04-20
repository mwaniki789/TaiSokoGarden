package com.example.taisokogarden

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.bumptech.glide.Glide
import com.loopj.android.http.RequestParams

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_payment)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

    //        extract/recieve/retrieve the data of the product data that has been passed by the intent
        val name=intent.getStringExtra("product_name")
        val cost=intent.getIntExtra("product_cost",0)
        val description=intent.getStringExtra("product_description")
        val photo=intent.getStringExtra("product_photo")

//        find textviews by id
        val txtName=findViewById<TextView>(R.id.txt_product_name)
        val txtCost=findViewById<TextView>(R.id.txt_product_cost)
        val txtDescription=findViewById<TextView>(R.id.txt_product_description)
        val txtPhoto=findViewById<ImageView>(R.id.txt_product_photo)

//        update text views with the values passed via the intent
        txtName.text=name
        txtCost.text="Ksh $cost"
        txtDescription.text=description

        val imageUrl = "https://mwaniki.alwaysdata.net/static/images/$photo}"
        Glide.with(this)
            .load(imageUrl)
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)
            // Make sure you have a placeholder image
            .into(txtPhoto)

//        find edittext
        val edtPhone=findViewById<EditText>(R.id.edt_phone)
        val payBtn=findViewById<Button>(R.id.pay)
        payBtn.setOnClickListener {
            val api="https://mwaniki.alwaysdata.net//api/mpesa_payment"
            val data= RequestParams()
            data.put("phone",edtPhone.text.toString().trim())
            data.put("amount",cost)

//            heper object to access post function from ApiHelper class
            val helper= ApiHelper(applicationContext)
            helper.post(api,data)
        }
    }
}