package com.sugerplus.ui.auth

import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLoginBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.Enums
import com.sugerplus.util.moveActivity
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class LoginActivity : BaseActivity<ActivityLoginBinding>() {
    private lateinit var viewModel: M2ViewModel

    override fun getViewBinding(): ActivityLoginBinding {
        return ActivityLoginBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included.btnAction.text = getString(R.string.login)
        viewModel = ViewModelProvider(this@LoginActivity)[M2ViewModel::class.java]

    }

    override fun initControl() {
        binding.included.btnAction.setOnClickListener { doLogin() }
        binding.tvForgot.setOnClickListener { moveActivity(ForgetPasswordActivity::class.java) }
        binding.tvBack.setOnClickListener { finish() }
        binding.tvDnotHaveAccount.setOnClickListener { moveActivity(SignupActivity::class.java) }
    }

    private fun doLogin() {
        val email = binding.edtEmail.text.toString()
        val password = binding.edtPassword.text.toString().trim()
        if (email.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (password.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_password))
        } else if (password.length < 6) {
            showToastMessage(getString(R.string.plz_enter_valid_password))
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.email.toString()] = email
            params[Enums.password.toString()] = params
            viewModel.doLogin(params)
        }
    }

    override fun observer() {
        viewModel.loginRes.observe(this@LoginActivity) {
            it.response?.let { moveActivity(HomeActivity::class.java) }
        }

    }


}