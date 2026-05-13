package com.example.carpenter

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class DesignActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_design)

        val sofa = findViewById<CardView>(R.id.sofaCategory)
        val bed = findViewById<CardView>(R.id.bedCategory)
        val table = findViewById<CardView>(R.id.tableCategory)
        val cabinet = findViewById<CardView>(R.id.cabinetCategory)
        val portfolioBtn = findViewById<Button>(R.id.portfolioBtn)

        sofa.setOnClickListener {
            startActivity(Intent(this, SofaListActivity::class.java))
        }

        bed.setOnClickListener {
            startActivity(Intent(this, BedListActivity::class.java))
        }

        table.setOnClickListener {
            startActivity(Intent(this, TableListActivity::class.java))
        }

        cabinet.setOnClickListener {
            Toast.makeText(this, "Cabinet clicked", Toast.LENGTH_SHORT).show()
            startActivity(Intent(this, CabinetListActivity::class.java))
        }

        portfolioBtn.setOnClickListener {
            startActivity(Intent(this, PortfolioActivity::class.java))
        }
    }
}
