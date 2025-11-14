package com.example.midterm

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MyCartActivity : AppCompatActivity() {

    private var unitPrice: Int = 0
    private var quantity: Int = 1

    private lateinit var tvQuantity: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvSubtotal: TextView
    private lateinit var tvCartProductPrice: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_my_cart)

        tvQuantity = findViewById(R.id.tvQuantity)
        tvTotal = findViewById(R.id.tvTotal)
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvCartProductPrice = findViewById(R.id.tvCartProductPrice)

        val btnPlus = findViewById<Button>(R.id.btnPlus)
        val btnMinus = findViewById<Button>(R.id.btnMinus)
        val btnPlaceOrder = findViewById<Button>(R.id.btnPlaceOrder)
        val btnBack = findViewById<ImageButton>(R.id.btnBack)

        unitPrice = intent.getIntExtra("price", 0)
        tvCartProductPrice.text = "${unitPrice}$"
        updateTotals()

        btnPlus.setOnClickListener {
            quantity++
            updateTotals()
        }

        btnMinus.setOnClickListener {
            if (quantity > 1) {
                quantity--
                updateTotals()
            } else {
                Toast.makeText(this, "Quantity cannot be less than 1", Toast.LENGTH_SHORT).show()
            }
        }

        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, SuccessActivity::class.java)
            startActivity(intent)
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun updateTotals() {
        tvQuantity.text = quantity.toString()
        val total = unitPrice * quantity
        tvTotal.text = "Total: ${total}$"
        tvSubtotal.text = "Subtotal (${quantity} item${if (quantity > 1) "s" else ""})"
    }
}
