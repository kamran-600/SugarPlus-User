package com.sugerplus.ui.other

import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityChangeLanguageBinding
import com.sugerplus.util.setStatusBarTransparentNew

class ChangeLanguageActivity : BaseActivity<ActivityChangeLanguageBinding>() {
    override fun getViewBinding(): ActivityChangeLanguageBinding {
        return ActivityChangeLanguageBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        setStatusBarTransparentNew()
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
       binding.tvlanguage.setOnClickListener { onBackPressed() }
        binding.constraintLayout11.setOnClickListener {
            binding.constraintLayout11.setBackgroundDrawable(resources.getDrawable(R.drawable.add_bg))
            binding.textView51.setTextColor(resources.getColor(R.color.white))

            binding.constraintLayout10.setBackgroundDrawable(resources.getDrawable(R.drawable.rec_8brgs))
            binding.textView52.setTextColor(resources.getColor(R.color.black))
        }
        binding.constraintLayout10.setOnClickListener {
            binding.constraintLayout10.setBackgroundDrawable(resources.getDrawable(R.drawable.add_bg))
            binding.textView52.setTextColor(resources.getColor(R.color.white))

            binding.constraintLayout11.setBackgroundDrawable(resources.getDrawable(R.drawable.rec_8brgs))
            binding.textView51.setTextColor(resources.getColor(R.color.black))

        }
    }

    override fun observer() {

    }
}