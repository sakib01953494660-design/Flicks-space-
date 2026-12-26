package com.example.myapp

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(48, 48, 48, 48)
        }

        val label = TextView(this).apply {
            text = "আসসালামু আলাইকুম"
            textSize = 22f
            gravity = Gravity.CENTER
            visibility = View.GONE
        }

        val button = Button(this).apply {
            text = "দেখুন"
            setOnClickListener { label.visibility = View.VISIBLE }
        }

        layout.addView(button)
        layout.addView(label)
        setContentView(layout)
    }
}
