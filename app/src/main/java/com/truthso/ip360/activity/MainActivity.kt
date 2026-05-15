package com.truthso.ip360.activity

import android.app.Activity
import android.os.Bundle
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val tv = TextView(this).apply {
            text = "真相取证"
            textSize = 18f
            setPadding(48, 48, 48, 48)
        }
        setContentView(tv)
    }
}
