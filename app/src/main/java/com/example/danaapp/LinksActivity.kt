package com.example.danaapp

import Link
import LinkAdapter
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class LinksActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_links)

        val recyclerView: RecyclerView = findViewById(R.id.recyclerViewLinks)

        // Crear una lista de enlaces de interés
        val linkList = listOf(
            Link(
                "GT AUTOMOCIÓN ANGEL GAITÁN",
                "Dirección: C/ Antonio Guardiola Sáez, 15 CP: 28300, Aranjuez, Madrid.",
                "https://gtautomocion.shop/",

            ),
            Link(
                "Ministerio de Asuntos Exteriores",
                "Ayuda a las víctimas de las inundaciones de Valencia",
                "https://www.exteriores.gob.es/Consulados/ginebra/es/Comunicacion/Noticias/Paginas/Articulos/20241031_ayuda-victimas-inundaciones-valencia.aspx"
            ),
            Link(
                "RTVE",
                "DONATIVOS VICTIMAS INUNDACION DANA",
                "https://www.rtve.es/noticias/ayuda-victimas-de-la-dana/"
            )
        )


        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = LinkAdapter(linkList)
    }
}
