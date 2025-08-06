package com.example.danaapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Botón para ver zonas afectadas
        val buttonAffected: Button = findViewById(R.id.buttonAffected)
        buttonAffected.setOnClickListener {
            // Lógica para ver zonas afectadas
            val intent = Intent(this, VolunteerActivity::class.java)
            startActivity(intent)
        }

        // Botón para ayuda para los afectados
        val buttonAffectedHelp: Button = findViewById(R.id.buttonAffectedHelp)
        buttonAffectedHelp.setOnClickListener {
            // Lógica para ayuda a los afectados
            val intent = Intent(this, AffectedActivity::class.java)
            startActivity(intent)
        }

        // Botón para voluntarios
        val buttonVolunteer: Button = findViewById(R.id.buttonVolunteer)
        buttonVolunteer.setOnClickListener {
            // Lógica para ir a voluntarios
            val intent = Intent(this, AffectedActivity::class.java)
            startActivity(intent)

        }

        // Botón para "Acceso a Enlaces"
        val buttonLinks: Button = findViewById(R.id.buttonLinks)
        buttonLinks.setOnClickListener {
            // Lógica para ir a la actividad de enlaces
            val intent = Intent(this, LinksActivity::class.java)
            startActivity(intent)
        }
    }
}
