package com.sugerplus.ui.other

import android.app.Activity
import android.content.Intent
import android.net.Uri
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityContactUsBinding
import com.sugerplus.util.setStatusBarTransparentNew

class ContactUsActivity : BaseActivity<ActivityContactUsBinding>() {
    override fun getViewBinding(): ActivityContactUsBinding {
        return ActivityContactUsBinding.inflate(layoutInflater)

    }
    override fun initViews() {
    }
    override fun initControl() {
        setStatusBarTransparentNew()
        binding.ivTwitter.setOnClickListener { twitter() }
        binding.ivfacebook.setOnClickListener { faceBook() }
        binding.ivinstragram.setOnClickListener { instraGram() }
        binding.linkedIn.setOnClickListener { linkedIn() }
        binding.tvBack.setOnClickListener { onBackPressed() }
    }
    override fun observer() {
    }
    private fun twitter(){
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://twitter.com/"))
        startActivity(intent)
    }
    private fun faceBook(){
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://facebook.com/"))
        startActivity(intent)
    }
    private fun instraGram(){
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://instagram.com/"))
        startActivity(intent)
    }
    private fun linkedIn(){
        val intent = Intent(
            Intent.ACTION_VIEW,
            Uri.parse("https://linkedin.com/"))
        startActivity(intent)
    }
}