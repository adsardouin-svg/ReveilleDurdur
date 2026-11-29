package com.dom.reveilforce

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.WindowManager
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class AlarmRingActivity : AppCompatActivity() {

    private var expectedAnswer: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showOverLockScreen()
        setContentView(R.layout.activity_alarm_ring)

        val tvChallenge: TextView = findViewById(R.id.tvChallenge)
        val etAnswer: EditText = findViewById(R.id.etAnswer)
        val btnDismiss: Button = findViewById(R.id.btnDismiss)

        val a = Random.nextInt(6, 20)
        val b = Random.nextInt(5, 15)
        expectedAnswer = a + b
        tvChallenge.text = "Résous : $a + $b = ?"

        btnDismiss.setOnClickListener {
            val userInput = etAnswer.text.toString().trim().toIntOrNull()
            if (userInput == expectedAnswer) {
                stopService(Intent(this, AlarmService::class.java))
                Toast.makeText(this, "Alarme arrêtée", Toast.LENGTH_SHORT).show()
                finish()
            } else {
                etAnswer.text.clear()
                Toast.makeText(this, "Mauvaise réponse, réessaie !", Toast.LENGTH_SHORT).show()
            }
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                Toast.makeText(
                    this@AlarmRingActivity,
                    "Résous le calcul pour arrêter l'alarme",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })
    }

    private fun showOverLockScreen() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O_MR1) {
            setShowWhenLocked(true)
            setTurnScreenOn(true)
        } else {
            @Suppress("DEPRECATION")
            window.addFlags(
                WindowManager.LayoutParams.FLAG_SHOW_WHEN_LOCKED or
                    WindowManager.LayoutParams.FLAG_TURN_SCREEN_ON or
                    WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON
            )
        }
    }
}
