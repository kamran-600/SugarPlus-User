package com.sugerplus.ui.auth

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityForgetPasswordBinding

class ForgetPasswordActivity : BaseActivity<ActivityForgetPasswordBinding>() {


    override fun getViewBinding(): ActivityForgetPasswordBinding =
        ActivityForgetPasswordBinding.inflate(layoutInflater)

    override fun initViews() {
        binding.included.btnAction.text= getString(R.string.get_link)
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {
    }
}