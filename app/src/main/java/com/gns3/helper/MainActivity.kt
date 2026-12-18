package com.gns3.helper

import android.os.Bundle
import android.util.Log
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("GNS3", "onCreate started")
        val tv = TextView(this)
        tv.text = "GNS3 Helper running"
        setContentView(tv)
        Log.d("GNS3", "onCreate done")
    }
}
