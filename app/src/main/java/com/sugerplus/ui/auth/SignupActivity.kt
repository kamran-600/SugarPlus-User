package com.sugerplus.ui.auth

import android.util.Patterns
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySignupBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.Enums
import com.sugerplus.util.moveActivity
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class SignupActivity : BaseActivity<ActivitySignupBinding>() {
    private lateinit var viewModel: M2ViewModel

    override fun getViewBinding(): ActivitySignupBinding {
        return ActivitySignupBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included2.btnAction.text = getString(R.string.sign_up)
        viewModel = ViewModelProvider(this@SignupActivity)[M2ViewModel::class.java]
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
        binding.included2.btnAction.setOnClickListener {signup()}
    }

    override fun observer() {
        viewModel.signupRes.observe(this@SignupActivity) {
            it.response?.let { moveActivity(HomeActivity::class.java) }
        }

    }

    private fun signup() {
        val firstName = binding.edtFirstName.text.toString()
        val lastNeme = binding.edtLastName.text.toString()
        val email = binding.edtEmail.text.toString()
        val password = binding.edtPassword.text.toString().trim()
        val confirmPassword = binding.confirmPassword.text.toString().trim()
        if (firstName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_first_name))
        } else if (lastNeme.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_last_name))
        } else if (Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (password.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_password))
        } else if (password.length < 6) {
            showToastMessage(getString(R.string.plz_enter_valid_password))
        } else if (confirmPassword.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_confirm_password))
        } else if (confirmPassword == password) {
            showToastMessage(getString(R.string.match_password))
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.first_name.toString()] = firstName
            params[Enums.last_name.toString()] = lastNeme
            params[Enums.email.toString()] = email
            params[Enums.password.toString()] = params
            viewModel.doSignup(params)
        }


    }

}