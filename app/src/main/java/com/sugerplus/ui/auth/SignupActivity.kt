package com.sugerplus.ui.auth

import android.util.Log
import android.util.Patterns
import android.view.View
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySignupBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.ui.splash.SplashActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.moveActivity
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class SignupActivity : BaseActivity<ActivitySignupBinding>() {
    private lateinit var viewModel: M2ViewModel
    val TAG = SplashActivity::class.java.simpleName

    override fun getViewBinding(): ActivitySignupBinding {
        return ActivitySignupBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included2.btnAction.text = getString(R.string.sign_up)
        viewModel = ViewModelProvider(this@SignupActivity)[M2ViewModel::class.java]
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
        binding.included2.btnAction.setOnClickListener { signup() }
        CommonUtils.showHidePass(binding.imageView15, binding.edtPassword, this)
        CommonUtils.showHidePass(binding.imageView16, binding.confirmPassword, this)

        binding.language.setOnClickListener {
            if (binding.includedLanguage.mainLayout11.isVisible) {
                binding.includedLanguage.mainLayout11.visibility = View.GONE
            } else {
                binding.includedLanguage.mainLayout11.visibility = View.VISIBLE
            }
        }


        binding.includedLanguage.layoutArbic.setOnClickListener {
            binding.imgLanguage.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    R.drawable.language_flag_arabic
                )
            )
            binding.includedLanguage.mainLayout11.visibility = View.GONE
        }

        binding.includedLanguage.layoutEnglish.setOnClickListener {
            binding.imgLanguage.setImageDrawable(
                ContextCompat.getDrawable(
                    this,
                    R.drawable.language_flag_english
                )
            )
            binding.includedLanguage.mainLayout11.visibility = View.GONE

        }
    }

    override fun observer() {
        viewModel.progress.observe(this@SignupActivity) {
            CommonUtils.commonActionButton(binding.included2, it)
        }
        viewModel.error.observe(this@SignupActivity) {
            ErrorUtil.handlerGeneralError(this, it)

            if (it.message?.trim() == "HTTP 400 Bad Request") {
                showToastMessage("This email is already exist , Please use another Email ID.")
            }

        }
        viewModel.signupRes.observe(this@SignupActivity) {


            Log.e(TAG, "laxman: ${it.message}")
            it.response?.let {
                val jsonString = Gson().toJson(it)
                moveActivity(HomeActivity::class.java)
                sharedPreference.isLogin = true
                sharedPreference.userDetails = jsonString
                sharedPreference.accessToken = it.access_token ?: ""
                sharedPreference.firstName = it.first_name ?: ""
                sharedPreference.lastName = it.last_name ?: ""
                sharedPreference.email_id = it.email ?: ""
                sharedPreference.mobileNumber = it.mobile_number ?: ""
            }
        }

    }

    private fun signup() {
        val firstName = binding.edtFirstName.text.toString()
        val lastName = binding.edtLastName.text.toString()
        val email = binding.edtEmail.text.toString()
        val password = binding.edtPassword.text.toString().trim()
        val confirmPassword = binding.confirmPassword.text.toString().trim()
        if (firstName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_first_name))
        } else if (lastName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_last_name))
        } else if (email.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToastMessage(getString(R.string.plz_enter_valid_email))
        } else if (password.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_password))
        } else if (password.length < 6) {
            showToastMessage(getString(R.string.plz_enter_valid_password))
        } else if (confirmPassword.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_confirm_password))
        } else if (confirmPassword != password) {
            showToastMessage(getString(R.string.match_password))
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.first_name.toString()] = firstName
            params[Enums.last_name.toString()] = lastName
            params[Enums.email.toString()] = email
            params[Enums.password.toString()] = password
            params[Enums.latitude.toString()] = "28.3444"
            params[Enums.longitude.toString()] = "77.4354"
            params[Enums.device_token.toString()] = sharedPreference.deviceToken
            params[Enums.confirm_password.toString()] = confirmPassword
            viewModel.doSignup(params)
        }


    }

}