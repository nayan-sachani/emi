package com.example.fincalc // <--- Ye line apne purane code se match kar lena

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.pow

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // --- VIEWS INITIALIZATION ---
        val etLoanAmount = findViewById<EditText>(R.id.etLoanAmount)
        val etInterestRate = findViewById<EditText>(R.id.etInterestRate)
        val etYears = findViewById<EditText>(R.id.etYears)
        val btnCalcEMI = findViewById<Button>(R.id.btnCalcEMI)
        val tvEMIResult = findViewById<TextView>(R.id.tvEMIResult)

        val etIncome = findViewById<EditText>(R.id.etIncome)
        val btnCalcTax = findViewById<Button>(R.id.btnCalcTax)
        val tvTaxResult = findViewById<TextView>(R.id.tvTaxResult)

        // --- EMI CALCULATION ---
        btnCalcEMI.setOnClickListener {
            val principal = etLoanAmount.text.toString().toDoubleOrNull()
            val rate = etInterestRate.text.toString().toDoubleOrNull()
            val years = etYears.text.toString().toDoubleOrNull()

            if (principal != null && rate != null && years != null) {
                val r = rate / 12 / 100
                val n = years * 12
                val emi = (principal * r * (1 + r).pow(n)) / ((1 + r).pow(n) - 1)
                tvEMIResult.text = "Monthly EMI: ₹${String.format("%.2f", emi)}"
            } else {
                Toast.makeText(this, "⚠️ Please enter valid loan details", Toast.LENGTH_SHORT).show()
            }
        }

        // --- TAX CALCULATION (NEW REGIME) ---
        btnCalcTax.setOnClickListener {
            val income = etIncome.text.toString().toDoubleOrNull()

            if (income != null) {
                val tax = calculateTax(income)
                tvTaxResult.text = "Tax Payable: ₹${String.format("%.2f", tax)}"
            } else {
                Toast.makeText(this, "⚠️ Enter Income first", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun calculateTax(income: Double): Double {
        if (income <= 700000) return 0.0 // Rebate u/s 87A

        var tax = 0.0
        // Slabs logic for New Regime
        if (income > 300000) {
            if (income <= 600000) {
                tax += (income - 300000) * 0.05
            } else {
                tax += 15000
                if (income <= 900000) {
                    tax += (income - 600000) * 0.10
                } else {
                    tax += 30000
                    if (income <= 1200000) {
                        tax += (income - 900000) * 0.15
                    } else {
                        tax += 45000
                        if (income <= 1500000) {
                            tax += (income - 1200000) * 0.20
                        } else {
                            tax += 60000
                            tax += (income - 1500000) * 0.30
                        }
                    }
                }
            }
        }
        return tax
    }
}