package com.sugerplus.ui.auth

import android.os.Build
import androidx.annotation.RequiresApi
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityChangePasswordBinding
import com.sugerplus.util.CommonUtils

class ChangePasswordActivity : BaseActivity<ActivityChangePasswordBinding>() {
    override fun getViewBinding(): ActivityChangePasswordBinding {
        return ActivityChangePasswordBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        CommonUtils.changeStatusBar(this@ChangePasswordActivity)
        binding.includedBtn.btnAction.text = getString(R.string.change_password)
    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }

    }

    override fun observer() {
    }
}