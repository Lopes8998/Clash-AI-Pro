package com.clashaipro.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView
import android.widget.LinearLayout

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setPadding(30, 30, 30, 30)
        layout.setBackgroundColor(Color.rgb(20, 25, 40))

        val titulo = TextView(this)
        titulo.text = "CLASH AI PRO"
        titulo.textSize = 30f
        titulo.setTextColor(Color.WHITE)

        val status = TextView(this)
        status.text = "\nAssistente de batalha\n\nAnálise de partidas\n\nRecomendações de cartas\n\nEstratégias em tempo real"
        status.textSize = 18f
        status.setTextColor(Color.WHITE)

        layout.addView(titulo)
        layout.addView(status)

        setContentView(layout)
    }
}
