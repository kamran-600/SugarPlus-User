package com.sugerplus.ui.auth

import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLoginBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.moveActivity

class LoginActivity : BaseActivity<ActivityLoginBinding>() {


    override fun getViewBinding(): ActivityLoginBinding {
        return ActivityLoginBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included.btnAction.text= getString(R.string.login)

    }

    override fun initControl() {
        binding.included.btnAction.setOnClickListener { moveActivity(HomeActivity::class.java) }
        binding.tvForgot.setOnClickListener { moveActivity(ForgetPasswordActivity::class.java) }
        binding.tvBack.setOnClickListener { finish() }
        binding.tvDnotHaveAccount.setOnClickListener { moveActivity(SignupActivity::class.java) }
    }

    override fun observer() {
    }


}