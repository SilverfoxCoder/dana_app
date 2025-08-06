package com.example.danaapp
import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity
class ServicioVoluntario : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_volunteer)

        // Encuentra el WebView en el layout
        val webView: WebView = findViewById(R.id.webViewMap)

        // Habilitar JavaScript en el WebView
        webView.settings.javaScriptEnabled = true

        // Configurar el WebViewClient para manejar enlaces internos sin abrir en un navegador externo
        webView.webViewClient = WebViewClient()

        // Cargar el URL del mapa
        val url = "https://ajudadana.es/"
        webView.loadUrl(url)
    }
}
