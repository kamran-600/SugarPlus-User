package com.sugerplus.ui.auth

import android.util.Log
import android.util.Patterns
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityForgetPasswordBinding
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class ForgetPasswordActivity : BaseActivity<ActivityForgetPasswordBinding>() {
    val TAG = ForgetPasswordActivity::class.java.simpleName
    lateinit var viewModel: M2ViewModel
    override fun getViewBinding(): ActivityForgetPasswordBinding =
        ActivityForgetPasswordBinding.inflate(layoutInflater)

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included.btnAction.text= getString(R.string.get_link)
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
        binding.included.btnAction.setOnClickListener {
            val email = binding.editTextText5.text.toString().trim()
            if (email.isEmpty())
                    showToastMessage(getString(R.string.plz_enter_email))
            else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                showToastMessage(getString(R.string.plz_enter_valid_email))
            }else{
                val params = HashMap<Any?,Any?>()
                params[Enums.email.toString()] =email
                viewModel.forgetPassword(params, language = sharedPreference.language)

            }

        }
    }

    override fun observer() {
        viewModel.error.observe(this){
            ErrorUtil.handlerGeneralError(this, it)
        }
        viewModel.progress.observe(this){
            if (it) CommonUtils.commonActionButton(binding.included,true)
            else CommonUtils.commonActionButton(binding.included,false)

        }
        viewModel.forgetRes.observe(this){
            //showToastMessage(it.message?:"")
        }
    }
}