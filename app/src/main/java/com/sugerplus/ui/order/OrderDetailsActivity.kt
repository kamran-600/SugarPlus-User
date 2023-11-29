package com.sugerplus.ui.order

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityOrderDetailsBinding
import com.sugerplus.util.moveActivity

class OrderDetailsActivity : BaseActivity<ActivityOrderDetailsBinding>() {

    override fun getViewBinding(): ActivityOrderDetailsBinding {
        return ActivityOrderDetailsBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.includedrrr.btnAction.text = getString(R.string.t_continue)
        binding.includedrrr.mainLayout.setOnClickListener {
        }

    }

    override fun initControl() {
    }

    override fun observer() {
    }
}