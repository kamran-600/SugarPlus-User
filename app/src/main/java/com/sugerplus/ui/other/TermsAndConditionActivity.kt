package com.sugerplus.ui.other

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityTermsAndConditionBinding

class TermsAndConditionActivity : BaseActivity<ActivityTermsAndConditionBinding>() {

    override fun getViewBinding(): ActivityTermsAndConditionBinding {
       return ActivityTermsAndConditionBinding.inflate(layoutInflater)
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }

    }

    override fun observer() {

    }
}