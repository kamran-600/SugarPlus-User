package com.sugerplus.ui.other

import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityChangeLanguageBinding

class ChangeLanguageActivity : BaseActivity<ActivityChangeLanguageBinding>() {

    override fun getViewBinding(): ActivityChangeLanguageBinding {
        return ActivityChangeLanguageBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {

    }
}