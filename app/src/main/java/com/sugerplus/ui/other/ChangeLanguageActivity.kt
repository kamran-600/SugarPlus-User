package com.sugerplus.ui.other

import com.sugerplus.R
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
        binding.included3.btnAction.text = getString(R.string.save)
    }

    override fun observer() {

    }
}