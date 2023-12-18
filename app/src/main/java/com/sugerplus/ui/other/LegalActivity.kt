package com.sugerplus.ui.other

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityLegalBinding

class LegalActivity : BaseActivity<ActivityLegalBinding>() {


    override fun getViewBinding(): ActivityLegalBinding {
       return ActivityLegalBinding.inflate(layoutInflater)
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {

    }
}