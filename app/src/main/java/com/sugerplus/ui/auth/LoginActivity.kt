package com.sugerplus.ui.auth

import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLoginBinding
import com.sugerplus.util.statusBarTransparentWithWhite

class LoginActivity : BaseActivity<ActivityLoginBinding>() {


    override fun getViewBinding(): ActivityLoginBinding {
        return ActivityLoginBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        statusBarTransparentWithWhite()
    }

    override fun initControl() {
    }

    override fun observer() {
    }


}