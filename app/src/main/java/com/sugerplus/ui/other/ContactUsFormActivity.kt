package com.sugerplus.ui.other

import android.app.Activity
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityContactUsFormBinding

class ContactUsFormActivity : BaseActivity<ActivityContactUsFormBinding>() {

    override fun getViewBinding(): ActivityContactUsFormBinding {
        return ActivityContactUsFormBinding.inflate(layoutInflater)
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {

    }
}