package com.example.carpenter

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // 🔹 Get data from previous screen
        val name = intent.getStringExtra("name")
        val material = intent.getStringExtra("material")
        val price = intent.getStringExtra("price")
        val image = intent.getIntExtra("image", 0)

        // 🔹 Set data to UI
        findViewById<TextView>(R.id.name).text = name
        findViewById<TextView>(R.id.material).text = "Material: $material"
        findViewById<TextView>(R.id.price).text = "Price: $price"
        findViewById<ImageView>(R.id.image).setImageResource(image)

        // 🔹 Button to open Estimator
        val btn = findViewById<Button>(R.id.estimateBtn)

        btn.setOnClickListener {
            val intent = Intent(this, EstimatorActivity::class.java)

            // 🔥 Passing data forward (important for project)
            intent.putExtra("material", material)
            intent.putExtra("price", price)

            startActivity(intent)
        }
    }
}