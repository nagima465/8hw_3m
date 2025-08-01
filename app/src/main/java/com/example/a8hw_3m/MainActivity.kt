package com.example.counterapp

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.a8hw_3m.R

class MainActivity : AppCompatActivity() {

    private var count = 0
    private var direction = Direction.UP

    enum class Direction {
        UP, DOWN
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.numberText)
        val button = findViewById<Button>(R.id.actionButton)

        updateUI(textView, button)

        button.setOnClickListener {
            when (direction) {
                Direction.UP -> {
                    if (count < 10) {
                        count++
                        if (count == 10) {
                            direction = Direction.DOWN
                        }
                    }
                }

                Direction.DOWN -> {
                    if (count > 0) {
                        count--
                        if (count == 0) {
                            direction = Direction.UP
                        }
                    }
                }
            }

            updateUI(textView, button)
        }
    }

    private fun updateUI(textView: TextView, button: Button) {
        textView.text = count.toString()
        button.text = if (direction == Direction.UP) "+" else "-"
    }
}
