package com.example.carpenter

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class EstimatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_estimator)

        val imageView = findViewById<ImageView>(R.id.selectedImage)
        val woodReqDisplay = findViewById<TextView>(R.id.woodRequirementDisplay)
        val length = findViewById<EditText>(R.id.length)
        val width = findViewById<EditText>(R.id.width)
        val pricePerSqFt = findViewById<EditText>(R.id.price)
        val laborCostInput = findViewById<EditText>(R.id.laborCost)
        val spinner = findViewById<Spinner>(R.id.materialSpinner)
        val button = findViewById<Button>(R.id.calcBtn)
        val result = findViewById<TextView>(R.id.result)

        // Material data
        val materials = arrayOf("Plywood", "Teak Wood", "MDF Board", "Sheesham Wood")
        val materialRates = arrayOf(80.0, 150.0, 45.0, 180.0)

        val adapterSpinner = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, materials)
        spinner.adapter = adapterSpinner

        // Receive data from previous screen
        val imageResId = intent.getIntExtra("image", R.drawable.sofa1)
        val furnitureName = intent.getStringExtra("name") ?: "Furniture"
        val woodNeededFromList = intent.getStringExtra("woodNeeded") ?: "40 sq.ft"

        imageView.setImageResource(imageResId)
        woodReqDisplay.text = "Standard Design Requirement: $woodNeededFromList"

        // Auto set material price
        spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                pricePerSqFt.setText(materialRates[position].toString())
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        // Calculate button
        button.setOnClickListener {
            val l = length.text.toString().toDoubleOrNull()
            val w = width.text.toString().toDoubleOrNull()
            val rate = pricePerSqFt.text.toString().toDoubleOrNull() ?: 0.0
            val labor = laborCostInput.text.toString().toDoubleOrNull() ?: 0.0

            if (l == null || w == null) {
                Toast.makeText(this, "Enter dimensions to calculate", Toast.LENGTH_SHORT).show()
            } else {
                val area = l * w
                val totalCost = (area * rate) + labor
                val materialName = materials[spinner.selectedItemPosition]

                val output = """
                    KASHTA-KALA QUOTE
                    
                    Furniture: $furnitureName
                    Wood Needed: $area sq.ft
                    Material: $materialName
                    Labor Cost: ₹$labor
                    
                    Total Cost: ₹$totalCost
                """.trimIndent()

                result.text = output
            }
        }
    }
}