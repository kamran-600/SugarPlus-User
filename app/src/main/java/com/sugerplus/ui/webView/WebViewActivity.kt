package com.sugerplus.ui.webView

import android.os.Bundle
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.sugerplus.R
import com.sugerplus.databinding.ActivityWebViewBinding

class WebViewActivity : AppCompatActivity() {
    lateinit var binding: ActivityWebViewBinding
    companion object {
        var productImage = ""

    }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityWebViewBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.btnClosed.setOnClickListener { finish() }
        binding.productImageWebView.webViewClient = WebViewClient()
        binding.productImageWebView.settings.javaScriptEnabled = true
        binding.productImageWebView.settings.builtInZoomControls = true
        binding.productImageWebView.settings.displayZoomControls = false
        binding.productImageWebView.settings.loadWithOverviewMode = true
        binding.productImageWebView.settings.useWideViewPort = true
        binding.productImageWebView.setInitialScale(1)
        binding.productImageWebView .loadUrl(productImage)

    }
}