package com.sugerplus.ui.other

import android.content.Intent
import com.dietstationrestaurant.Localization.LocaleHelper
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityChangeLanguageBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.setStatusBarTransparentNew
class ChangeLanguageActivity : BaseActivity<ActivityChangeLanguageBinding>() {
    override fun getViewBinding(): ActivityChangeLanguageBinding {
        return ActivityChangeLanguageBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        setStatusBarTransparentNew()
    }
    override fun initControl() {
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)
            binding.constraintLayout11.setBackgroundDrawable(resources.getDrawable(R.drawable.add_bg))
            binding.textView51.setTextColor(resources.getColor(R.color.white))

            binding.constraintLayout10.setBackgroundDrawable(resources.getDrawable(R.drawable.rec_8brgs))
            binding.textView52.setTextColor(resources.getColor(R.color.black))
        }else{
            binding.constraintLayout10.setBackgroundDrawable(resources.getDrawable(R.drawable.add_bg))
            binding.textView52.setTextColor(resources.getColor(R.color.white))

            binding.constraintLayout11.setBackgroundDrawable(resources.getDrawable(R.drawable.rec_8brgs))
            binding.textView51.setTextColor(resources.getColor(R.color.black))
        }
        binding.tvBack.setOnClickListener { finish() }
       binding.tvlanguage.setOnClickListener {
           startActivity(Intent(this,HomeActivity::class.java).putExtra("Account","Account"))
           finishAffinity()
       }
        binding.constraintLayout11.setOnClickListener {
            sharedPreference.language="ar"
            LocaleHelper.setLocale(this, sharedPreference.language)


            binding.constraintLayout11.setBackgroundDrawable(resources.getDrawable(R.drawable.add_bg))
            binding.textView51.setTextColor(resources.getColor(R.color.white))

            binding.constraintLayout10.setBackgroundDrawable(resources.getDrawable(R.drawable.rec_8brgs))
            binding.textView52.setTextColor(resources.getColor(R.color.black))
        }
        binding.constraintLayout10.setOnClickListener {
           sharedPreference.language="en"
            LocaleHelper.setLocale(this, sharedPreference.language)


            binding.constraintLayout10.setBackgroundDrawable(resources.getDrawable(R.drawable.add_bg))
            binding.textView52.setTextColor(resources.getColor(R.color.white))

            binding.constraintLayout11.setBackgroundDrawable(resources.getDrawable(R.drawable.rec_8brgs))
            binding.textView51.setTextColor(resources.getColor(R.color.black))

        }
    }

    override fun observer() {

    }
}