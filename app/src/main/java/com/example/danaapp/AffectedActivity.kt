package com.example.danaapp

import android.os.Bundle
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.appcompat.app.AppCompatActivity

class AffectedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_affected)

        // Encuentra el WebView en el layout
        val webView: WebView = findViewById(R.id.webViewAffectedHelp)

        // Habilitar JavaScript en el WebView
        webView.settings.javaScriptEnabled = true

        // Habilitar almacenamiento local (localStorage)
        webView.settings.domStorageEnabled = true

        // Configurar el WebViewClient para manejar enlaces internos sin abrir en un navegador externo
        webView.webViewClient = WebViewClient()

        // Configurar WebChromeClient para manejar alertas, progresos y otros eventos de JavaScript
        webView.webChromeClient = WebChromeClient()

        // Cargar el URL de ayuda para los afectados
        val url = "https://ajudadana.es/"
        webView.loadUrl(url)
    }
}

