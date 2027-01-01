package com.example.smartcallrecorder

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 48, 32, 32)

        val title = TextView(this)
        title.text = "Smart Call Recorder"
        title.textSize = 24f

        val status = TextView(this)
        status.text = "برنامه نصب و اجرا شده است."
        status.textSize = 18f

        val button = Button(this)
        button.text = "بررسی وضعیت"

        button.setOnClickListener {
            status.text =
                "این نسخه آزمایشی است؛ ضبط مکالمه هنوز فعال نشده است."
        }

        layout.addView(title)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }
}
