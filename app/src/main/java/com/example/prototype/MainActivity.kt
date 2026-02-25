package com.example.prototype

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.GestureDetector
import android.view.MotionEvent
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.abs
 
class MainActivity : AppCompatActivity() {
    private lateinit var gestureDetector: GestureDetector

    @SuppressLint("ClickableViewAccessibility")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val tv = findViewById<TextView>(R.id.tv)
        
        gestureDetector = GestureDetector(this, object : GestureDetector.SimpleOnGestureListener() {
            override fun onDown(e: MotionEvent): Boolean {
                return true
            }

            override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
                tv.text = "Single Tap"
                Toast.makeText(this@MainActivity, "Single Tap", Toast.LENGTH_SHORT).show()
                return true
            }

            override fun onDoubleTap(e: MotionEvent): Boolean {
                tv.text = "Double Tap"
                Toast.makeText(this@MainActivity, "Double Tap", Toast.LENGTH_SHORT).show()
                return true
            }

            override fun onLongPress(e: MotionEvent) {
                tv.text = "Long Press"
                Toast.makeText(this@MainActivity, "Long Press", Toast.LENGTH_SHORT).show()
            }

            override fun onFling(
                e1: MotionEvent?,
                e2: MotionEvent,
                velocityX: Float,
                velocityY: Float
            ): Boolean {
                val diffX = e2.x - (e1?.x ?: 0f)
                if (abs(diffX) > 50 && abs(velocityX) > 100) {
                    if (diffX > 0) {
                        tv.text = getString(R.string.right_swipe)
                        Toast.makeText(this@MainActivity, "Right swipe", Toast.LENGTH_SHORT).show()
                    } else {
                        tv.text = getString(R.string.left_swipe)
                        Toast.makeText(this@MainActivity, "Left swipe", Toast.LENGTH_SHORT).show()
                    }
                    return true
                }
                return false
            }
        })

        tv.setOnTouchListener { v, event ->
            gestureDetector.onTouchEvent(event)
            if (event.action == MotionEvent.ACTION_UP) {
                v.performClick()
            }
            true
        }
    }
}
