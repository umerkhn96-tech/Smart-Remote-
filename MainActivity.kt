package com.example.smartremote

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val navy = Color.rgb(17, 31, 54)
    private val blue = Color.rgb(40, 112, 220)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(24, 28, 24, 24)
            setBackgroundColor(Color.rgb(245, 247, 251))
        }
        val title = TextView(this).apply {
            text = "SMART REMOTE"
            textSize = 25f
            setTextColor(navy)
            gravity = Gravity.CENTER
        }
        val subtitle = TextView(this).apply {
            text = "TCL TV  •  HAIER AC"
            textSize = 14f
            setTextColor(Color.DKGRAY)
            gravity = Gravity.CENTER
        }
        root.addView(title)
        root.addView(subtitle)
        root.addView(space(20))

        root.addView(section("TCL 4K ANDROID TV"))
        root.addView(info("TV remote connection is not configured yet."))
        root.addView(button("Open Android TV connection setup") {
            show("TV control requires pairing with your TCL TV on the same Wi-Fi. The TV's remote protocol must be enabled and paired.")
        })
        root.addView(space(18))

        root.addView(section("HAIER SMART INVERTER AC"))
        root.addView(info("Haier AC is visible in Google Home, but direct third-party control access must be configured."))
        root.addView(button("Open AC connection setup") {
            show("AC control requires an authorized Haier / Google Home integration. This starter app does not yet send commands to the AC.")
        })
        root.addView(space(18))

        root.addView(section("DEVICE STATUS"))
        root.addView(info("Not connected • Connect both devices on your home Wi-Fi."))
        root.addView(space(12))
        root.addView(TextView(this).apply {
            text = "This is the installable starter app. Real device control needs authorized device APIs and pairing; no buttons here pretend to control your devices."
            textSize = 12f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }

    private fun section(s: String) = TextView(this).apply {
        text = s; textSize = 17f; setTextColor(navy); setPadding(0, 8, 0, 8)
    }
    private fun info(s: String) = TextView(this).apply {
        text = s; textSize = 14f; setTextColor(Color.DKGRAY); setPadding(0, 4, 0, 10)
    }
    private fun space(h: Int) = Space(this).apply {
        layoutParams = LinearLayout.LayoutParams(1, h)
    }
    private fun button(s: String, action: () -> Unit) = Button(this).apply {
        text = s; setBackgroundColor(blue); setTextColor(Color.WHITE); setOnClickListener { action() }
    }
    private fun show(s: String) = android.app.AlertDialog.Builder(this)
        .setTitle("Connection required").setMessage(s).setPositiveButton("OK", null).show()
}
