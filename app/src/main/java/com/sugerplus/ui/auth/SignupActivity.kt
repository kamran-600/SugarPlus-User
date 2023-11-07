package com.sugerplus.ui.auth

import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySignupBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.moveActivity

class SignupActivity : BaseActivity<ActivitySignupBinding>() {

    override fun getViewBinding(): ActivitySignupBinding {
        return ActivitySignupBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included2.btnAction.text = getString(R.string.sign_up)
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
        binding.included2.btnAction.setOnClickListener { moveActivity(HomeActivity::class.java) }
    }

    override fun observer() {
    }
}