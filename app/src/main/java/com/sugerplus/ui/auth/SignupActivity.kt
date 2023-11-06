package com.sugerplus.ui.auth

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySignupBinding
class SignupActivity : BaseActivity<ActivitySignupBinding>() {

    override fun getViewBinding(): ActivitySignupBinding {
        return ActivitySignupBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {
    }
}