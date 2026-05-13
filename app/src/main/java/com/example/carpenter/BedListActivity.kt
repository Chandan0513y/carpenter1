package com.example.carpenter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class BedListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bed_list)

        val recyclerView = findViewById<RecyclerView>(R.id.bedRecycler)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Modern Bed Catalog with unique images
        val bedList = listOf(
            DesignItem("Royal King Bed", "Teak Wood", "₹45000", R.drawable.bed1, "75 sq.ft"),
            DesignItem("Storage Queen Bed", "Plywood", "₹28000", R.drawable.bed2, "60 sq.ft"),
            DesignItem("Minimalist Single Bed", "MDF Board", "₹12000", R.drawable.bed3, "35 sq.ft")
        )

        recyclerView.adapter = DesignAdapter(this, bedList)
    }
}
