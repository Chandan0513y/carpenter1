package com.example.carpenter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class SofaListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_sofa_list)

        val recyclerView = findViewById<RecyclerView>(R.id.sofaRecycler)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Updated sofa list with unique images for the last two items
        val sofaList = listOf(
            DesignItem("Modern L-Shape Sofa", "Premium Wood", "₹25000", R.drawable.sofa1, "45 sq.ft"),
            DesignItem("Classic Teak Sofa", "Teak Wood", "₹35000", R.drawable.sofa2, "50 sq.ft"),
            DesignItem("Compact Fabric Sofa", "MDF Wood", "₹15000", R.drawable.sofa6, "30 sq.ft"),
            DesignItem("Luxury Velvet Sofa", "Solid Wood", "₹45000", R.drawable.sofa7, "55 sq.ft")
        )

        recyclerView.adapter = DesignAdapter(this, sofaList)
    }
}
