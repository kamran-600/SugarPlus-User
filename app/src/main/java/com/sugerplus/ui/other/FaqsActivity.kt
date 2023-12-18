package com.sugerplus.ui.other

import android.app.Activity
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityFaqsBinding

class FaqsActivity : BaseActivity<ActivityFaqsBinding>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_faqs)
    }

    override fun getViewBinding(): ActivityFaqsBinding {
        return ActivityFaqsBinding.inflate(layoutInflater)
    }

    override fun initViews() {

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {

    }
}