package com.example.set2

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val resultsTextView = findViewById<TextView>(R.id.resultsTextView)
        val results = mutableListOf<String>()

        fun check(description: String, condition: Boolean) {
            val status = if (condition) "PASS" else "FAIL"
            results.add("$status: $description")
        }


        val lamp = Lamp()

        // Test 1
        lamp.turnOn()
        check("ON", lamp.isOn())
        lamp.turnOff()
        check("OFF (intensity 0)", !lamp.isOn() && lamp.getIntensity() == 0)

        // Test 2
        lamp.turnOn()
        repeat(9) { lamp.brighten() }
        check("Brightness = 10", lamp.getIntensity() == 10)

        // Test 3
        lamp.brighten()
        check("Brightness > 10 => burnout", lamp.isBulbBurned() && !lamp.isOn())

        // Test 4
        val dimLamp = Lamp()
        dimLamp.turnOn()
        dimLamp.dim()
        check("0 dim => lamp turn off", !dimLamp.isOn() && dimLamp.getIntensity() == 0)

        // Test 5
        val replaceLamp = Lamp()
        val success = replaceLamp.replaceBulb()
        check("Replace bulb while off", success)

        // Test 6
        replaceLamp.turnOn()
        val failure = !replaceLamp.replaceBulb()
        check("Replace bulb while on", failure)

        // Test 7
        val burnLamp = Lamp()
        burnLamp.turnOn()
        repeat(10){burnLamp.brighten()}
        burnLamp.turnOff()
        burnLamp.turnOn()
        check("No light from burned bulb", !burnLamp.isShining())

        resultsTextView.text = results.joinToString("\n")
    }
}