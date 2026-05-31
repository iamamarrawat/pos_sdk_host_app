package com.example.pos_sdk_host_app

import android.content.Intent
import android.os.Bundle
import android.widget.ToggleButton
import androidx.activity.ComponentActivity
import com.wink.winkpay.capture.image.ImagePipelineConfig
import com.wink.winkpay.ui.activity.WinkPayNativeActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.main_layout)

        val toggleRetinex = findViewById<ToggleButton>(R.id.toggleRetinex)

        toggleRetinex.setOnCheckedChangeListener { _, isChecked ->

            // 1. set SDK config globally
            ImagePipelineConfig.enableRetinex = isChecked

            // 2. open SDK activity
            val intent = Intent(this, WinkPayNativeActivity::class.java)
            startActivity(intent)
        }
    }
}