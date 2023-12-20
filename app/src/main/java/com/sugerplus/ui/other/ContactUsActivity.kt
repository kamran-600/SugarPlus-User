package com.sugerplus.ui.other

import android.app.Activity
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityContactUsBinding
import com.sugerplus.util.setStatusBarTransparentNew

class ContactUsActivity : BaseActivity<ActivityContactUsBinding>() {
    override fun getViewBinding(): ActivityContactUsBinding {
        return ActivityContactUsBinding.inflate(layoutInflater)
        setStatusBarTransparentNew()
    }
    override fun initViews() {
    }
    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }
    override fun observer() {
    }
}