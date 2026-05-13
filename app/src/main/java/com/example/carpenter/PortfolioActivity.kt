package com.example.carpenter

import android.os.Bundle
import android.widget.EditText
import android.widget.LinearLayout
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class PortfolioActivity : AppCompatActivity() {

    private lateinit var adapter: HistoryAdapter
    private val portfolioList = ArrayList<String>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_portfolio)

        val recyclerView = findViewById<RecyclerView>(R.id.portfolioRecycler)
        val addBtn = findViewById<FloatingActionButton>(R.id.addWorkBtn)

        recyclerView.layoutManager = LinearLayoutManager(this)
        
        // Pre-loaded sample finished works
        portfolioList.add("Premium Sofa Set - Completed for Mr. Sharma (May 2024)")
        portfolioList.add("Solid Teak Wood Dining Table - Export Quality (April 2024)")
        portfolioList.add("Modular Kitchen Cabinets - 100% Plywood (March 2024)")
        portfolioList.add("King Size Bed with Box Storage - Customer Design (Feb 2024)")
        
        adapter = HistoryAdapter(portfolioList)
        recyclerView.adapter = adapter

        addBtn.setOnClickListener {
            showAddWorkDialog()
        }
    }

    private fun showAddWorkDialog() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Enter Finished Work Details")

        val input = EditText(this)
        input.hint = "e.g., Sofa repair completed for Mr. X"
        val lp = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.MATCH_PARENT
        )
        input.layoutParams = lp
        
        val container = LinearLayout(this)
        container.orientation = LinearLayout.VERTICAL
        val params = LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT)
        params.setMargins(40, 0, 40, 0)
        container.addView(input, params)

        builder.setView(container)

        builder.setPositiveButton("Add") { dialog, _ ->
            val workDetails = input.text.toString()
            if (workDetails.isNotEmpty()) {
                portfolioList.add(0, workDetails) // Add to top
                adapter.notifyItemInserted(0)
                findViewById<RecyclerView>(R.id.portfolioRecycler).scrollToPosition(0)
            }
            dialog.dismiss()
        }
        builder.setNegativeButton("Cancel") { dialog, _ ->
            dialog.cancel()
        }

        builder.show()
    }
}
