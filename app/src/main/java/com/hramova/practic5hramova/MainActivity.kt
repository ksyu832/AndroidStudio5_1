package com.hramova.practic5hramova

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var rootLayout: ConstraintLayout
    private lateinit var textView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        rootLayout = findViewById(R.id.main)
        textView = findViewById(R.id.textView)

        ViewCompat.setOnApplyWindowInsetsListener(rootLayout) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val buttonRed: Button = findViewById(R.id.buttonRed)
        val buttonYellow: Button = findViewById(R.id.buttonYellow)
        val buttonGreen: Button = findViewById(R.id.buttonGreen)

        buttonRed.setOnClickListener {
            rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.redColor))
            textView.text = getString(R.string.red_color_text)
        }

        buttonYellow.setOnClickListener {
            rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.yellowColor))
            textView.text = getString(R.string.yellow_color_text)
        }

        buttonGreen.setOnClickListener {
            rootLayout.setBackgroundColor(ContextCompat.getColor(this, R.color.greenColor))
            textView.text = getString(R.string.green_color_text)
        }
    }
}