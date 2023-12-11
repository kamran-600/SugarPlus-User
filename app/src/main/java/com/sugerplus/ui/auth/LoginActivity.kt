package com.sugerplus.ui.auth

import android.util.Log
import androidx.lifecycle.ViewModelProvider
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLoginBinding
import com.sugerplus.model.ErrorModel
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.moveActivity
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class LoginActivity : BaseActivity<ActivityLoginBinding>() {
    private lateinit var viewModel: M2ViewModel
    private val TAG = LoginActivity::class.java.simpleName

    override fun getViewBinding(): ActivityLoginBinding {
        return ActivityLoginBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this@LoginActivity)[M2ViewModel::class.java]
        SharedPreferenceUtil.getInstance(this)
        FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                Log.e(TAG, "DEVICE_TOKEN ==>> ${token} ")
                SharedPreferenceUtil.getInstance(this).deviceToken = token
            }
        })
        binding.included.btnAction.text = getString(R.string.login)
    }

    override fun initControl() {
        binding.included.btnAction.setOnClickListener { doLogin() }
        binding.tvForgot.setOnClickListener { moveActivity(ForgetPasswordActivity::class.java) }
        binding.tvBack.setOnClickListener {   moveActivity(HomeActivity::class.java)}
        binding.tvDnotHaveAccount.setOnClickListener { moveActivity(SignupActivity::class.java) }

        binding.imageView12.setOnClickListener {
            CommonUtils.showHidePass(binding.imageView12, binding.edtPassword, this)
        }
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
            params[Enums.password.toString()] = password
            params[Enums.latitude.toString()] = "28.2233"
            params[Enums.longitude.toString()] = "77.23243"


            params[Enums.device_token.toString()] = SharedPreferenceUtil.getInstance(this).deviceToken

            viewModel.doLogin(params)
        }
    }

    override fun observer() {
        viewModel.progress.observe(this@LoginActivity) {
            CommonUtils.commonActionButton(binding.included, it)
        }
        viewModel.error.observe(this@LoginActivity) {
            val string = Gson().toJson(it)
            val errorModel: ErrorModel? = Gson().fromJson(string, ErrorModel::class.java)
            errorModel?.let {
                if (it.code == 405) {
            //        showToastMessage(getString(R.string.your_id_is_blocked))
                } else if (it.code == 400) {
                    showToastMessage(getString(R.string.user_does_not_exit))
                } else {
                    showToastMessage(it.message ?: "")
                }
            }

        }
        viewModel.loginRes.observe(this@LoginActivity) {
            it.response?.let {
                val jsonString = Gson().toJson(it)
                if (it.status == 0) {
                    moveActivity(HomeActivity::class.java)
                    sharedPreference.userDetails = jsonString
                    sharedPreference.accessToken = it.access_token ?: ""
                    sharedPreference.firstName = it.first_name ?: ""
                    sharedPreference.lastName = it.last_name ?: ""
                    sharedPreference.email_id = it.email ?: ""
                    sharedPreference.mobileNumber = it.mobile_number ?: ""
                    sharedPreference.isLogin = true
                    finish()
                } else {
             //       showToastMessage(getString(R.string.your_id_is_blocked))
                }

            } ?: kotlin.run {
                it.message?.let { it1 -> showToastMessage(it1) }

            }

        }

    }


}