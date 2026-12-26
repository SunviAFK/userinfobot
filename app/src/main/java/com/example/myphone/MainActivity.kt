package com.example.myphone

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder
import kotlin.concurrent.thread

class MainActivity : Activity() {

    private val botToken = "9005745348:AAGNCskUjEBAxxfuFurnYspn2-5Cu4lHB4k"
    private val chatId = "6912434472"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val status = TextView(this)
        status.text = "Ready. Tap to send a test message."

        val button = Button(this)
        button.text = "Send test"

        button.setOnClickListener {
            status.text = "Sending..."
            thread {
                val ok = sendTelegram("Hello from MyPhone")
                runOnUiThread {
                    status.text = if (ok) "Sent! Check Telegram." else "Failed — check the token."
                }
            }
        }

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(48, 48, 48, 48)
        layout.addView(status)
        layout.addView(button)

        setContentView(layout)
    }

    private fun sendTelegram(text: String): Boolean {
        val url = URL("https://api.telegram.org/bot$botToken/sendMessage")
        val conn = url.openConnection() as HttpURLConnection
        conn.requestMethod = "POST"
        conn.doOutput = true
        conn.setRequestProperty("Content-Type", "application/x-www-form-urlencoded")
        val body = "chat_id=$chatId&text=" + URLEncoder.encode(text, "UTF-8")
        conn.outputStream.use { it.write(body.toByteArray()) }
        val code = conn.responseCode
        conn.disconnect()
        return code == 200
    }
}
