package com.example.appbooking

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class FlightBookingActivity : AppCompatActivity() {

    private var adultCount = 1
    private var childCount = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_flight_booking)

        setupViews()
    }

    private fun setupViews() {
        val swapButton = findViewById<ImageView>(R.id.swapButton)
        val dateEdit = findViewById<EditText>(R.id.dateEdit)
        val adultMinus = findViewById<ImageButton>(R.id.adultMinus)
        val adultPlus = findViewById<ImageButton>(R.id.adultPlus)
        val childMinus = findViewById<ImageButton>(R.id.childMinus)
        val childPlus = findViewById<ImageButton>(R.id.childPlus)
        val adultCountText = findViewById<TextView>(R.id.adultCount)
        val childCountText = findViewById<TextView>(R.id.childCount)
        val searchButton = findViewById<Button>(R.id.searchButton)
        val fromEdit = findViewById<EditText>(R.id.fromEdit)
        val toEdit = findViewById<EditText>(R.id.toEdit)

        // Swap locations
        swapButton.setOnClickListener {
            val temp = fromEdit.text.toString()
            fromEdit.setText(toEdit.text.toString())
            toEdit.setText(temp)
        }

        // Date picker
        dateEdit.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePickerDialog = DatePickerDialog(
                this,
                { _, year, month, day ->
                    val selectedDate = String.format("%02d/%02d/%d", day, month + 1, year)
                    dateEdit.setText(selectedDate)
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePickerDialog.datePicker.minDate = System.currentTimeMillis()
            datePickerDialog.show()
        }

        // Adult counter
        adultMinus.setOnClickListener {
            if (adultCount > 1) {
                adultCount--
                adultCountText.text = String.format("%03d", adultCount)
            }
        }

        adultPlus.setOnClickListener {
            if (adultCount < 9) {
                adultCount++
                adultCountText.text = String.format("%03d", adultCount)
            }
        }

        // Child counter
        childMinus.setOnClickListener {
            if (childCount > 0) {
                childCount--
                childCountText.text = String.format("%03d", childCount)
            }
        }

        childPlus.setOnClickListener {
            if (childCount < 9) {
                childCount++
                childCountText.text = String.format("%03d", childCount)
            }
        }

        // Search button
        searchButton.setOnClickListener {
            val from = fromEdit.text.toString()
            val to = toEdit.text.toString()
            val date = dateEdit.text.toString()

            if (from.isEmpty() || to.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Searching flights...", Toast.LENGTH_SHORT).show()
                // Add your search logic here
            }
        }
    }
}