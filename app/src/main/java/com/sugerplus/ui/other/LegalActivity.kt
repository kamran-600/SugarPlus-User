package com.sugerplus.ui.other

import android.view.View
import android.webkit.WebView
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLegalBinding
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.viewmodel.M7ViewModel

class LegalActivity : BaseActivity<ActivityLegalBinding>(), View.OnClickListener {
    private lateinit var viewModel: M7ViewModel
    override fun getViewBinding(): ActivityLegalBinding {
        return ActivityLegalBinding.inflate(layoutInflater)

    }
    override fun initControl() {
        setStatusBarTransparentNew()
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
    }
    override fun initViews() {
        if (intent.hasExtra("TermsCondition")){
            binding.tvName.text="Terms & Conditions"
            val url = "http://3.29.249.35:3000/api/user/get_cms/"
            binding.webview.settings.javaScriptEnabled = true
            binding.webview.loadUrl(url)
        }else if (intent.hasExtra("PrivacyPolicy")){
            binding.tvName.text="Privacy Policy"
            val url = "http://3.29.249.35:3000/api/user/get_cms"
            binding.webview.settings.javaScriptEnabled = true
            binding.webview.loadUrl(url)
        }else if (intent.hasExtra("Legal")){

        }else if (intent.hasExtra("Help")){
            binding.tvName.text="Help"
        }
        binding.tvBack.setOnClickListener { onBackPressed() }
    }


    override fun observer() {

    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.tvBack -> {
                onBackPressed()
            }
        }
    }
}