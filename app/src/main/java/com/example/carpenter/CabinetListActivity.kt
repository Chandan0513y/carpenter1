package com.example.carpenter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class CabinetListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cabinet_list)

        val recyclerView = findViewById<RecyclerView>(R.id.cabinetRecycler)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Updated Cabinet list to use DesignAdapter (enabling favorite button)
        val cabinetList = listOf(
            DesignItem("Modern Kitchen Cabinet", "Plywood", "₹20000", R.drawable.cabinet1, "30 sq.ft"),
            DesignItem("Office Almirah", "Solid Wood", "₹25000", R.drawable.cabinet2, "35 sq.ft"),
            DesignItem("Corner Wardrobe", "Teak Wood", "₹30000", R.drawable.cabinet3, "40 sq.ft")
        )

        recyclerView.adapter = DesignAdapter(this, cabinetList)
    }
}
