package com.sugerplus.ui.changePasswordScreen

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.os.Handler
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.databinding.ActivityChangePasswordBinding
import com.sugerplus.databinding.LayoutChangepasswordBinding
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.isValidPassword
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M7ViewModel

class ChangePasswordActivity : AppCompatActivity(), View.OnClickListener {
    lateinit var binding: ActivityChangePasswordBinding
    private lateinit var viewModel: M7ViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityChangePasswordBinding.inflate(layoutInflater)
        setContentView(binding.root)
        initview()
        initcontrol()
        observer()
        setStatusBarTransparentNew()
    }

    private fun initview() {
        if (SharedPreferenceUtil.getInstance(this).language=="ar"){
            binding.changeBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(R.drawable.pink_arrow),null)
        }
        binding.changeBack.setOnClickListener(this)
        binding.btChangePassword.setOnClickListener(this)
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
    }
    private fun initcontrol() {
        binding.ivCurrentP.setOnClickListener {
            CommonUtils.showHidePass(binding.ivCurrentP, binding.etCurrentPass, this)
        }
        binding.ivNewP.setOnClickListener {
            CommonUtils.showHidePass(binding.ivNewP, binding.etNewPass, this)
        }
        binding . ivReNewP . setOnClickListener {
            CommonUtils.showHidePass(binding.ivReNewP, binding.etReNewPass, this)
        }
    }
    private fun observer() {
        viewModel.responseChangePassword.observe(this) {
            passwordChangeDialog()
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressbar.visibility = View.VISIBLE
            } else {
                binding.progressbar.visibility = View.GONE
            }
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }

    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.changeBack -> {
                onBackPressed()
            }

            R.id.btChangePassword -> {
                if (binding.etCurrentPass.text.toString().isNullOrEmpty()) {
                    showToastMessage(getString(R.string.please_enter_current_password))
                } else if (binding.etNewPass.text.toString().isNullOrEmpty()) {
                    showToastMessage(getString(R.string.please_enter_new_password))
                } else if (!binding.etNewPass.text.toString().isValidPassword) {
                    showToastMessage(getString(R.string.valid_pass))
                } else if (binding.etReNewPass.text.toString().isNullOrEmpty()) {
                    showToastMessage(getString(R.string.please_re_enter_new_password))
                } else if (binding.etNewPass.text.toString() != binding.etReNewPass.text.toString()) {
                    showToastMessage(getString(R.string.password_mismatch))
                } else {
                    viewModel.changePassword(
                        access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                        SharedPreferenceUtil.getInstance(this).language,
                        current_password = binding.etCurrentPass.text.toString(),
                        new_password = binding.etNewPass.text.toString()
                    )
                }

            }
        }
    }

    private fun passwordChangeDialog() {
        val binding = LayoutChangepasswordBinding.inflate(layoutInflater)
        val myBuilder = AlertDialog.Builder(this, 0).create()
        myBuilder.setCanceledOnTouchOutside(false)
        myBuilder.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        myBuilder.apply {
            setView(binding.root)
            setCancelable(false)
        }.show()
        binding.tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finishAffinity()
        }
        myBuilder.setCancelable(true)
        myBuilder.show()
        myBuilder.lifecycle.addObserver(LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_DESTROY) {
                onVisibity(false)
            }
            if (event == Lifecycle.Event.ON_RESUME) {
                Handler().postDelayed({
                    onVisibity(true)
                }, 10)
            }
        })
    }

    private fun onVisibity(boo: Boolean) {
        binding.vv.isVisible = boo
    }
}