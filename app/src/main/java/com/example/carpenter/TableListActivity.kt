package com.example.carpenter

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class TableListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_table_list)
        
        supportActionBar?.title = "Modern Tables"

        val recyclerView = findViewById<RecyclerView>(R.id.tableRecycler)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Populating the list with your specific table images
        val tableList = listOf(
            DesignItem("Premium Dining Table", "Teak Wood", "₹12000", R.drawable.table1, "25 sq.ft"),
            DesignItem("Office Study Desk", "Plywood", "₹8500", R.drawable.table2, "20 sq.ft"),
            DesignItem("Modern Coffee Table", "Solid Wood", "₹5500", R.drawable.table3, "12 sq.ft")
        )

        recyclerView.adapter = DesignAdapter(this, tableList)
    }
}
