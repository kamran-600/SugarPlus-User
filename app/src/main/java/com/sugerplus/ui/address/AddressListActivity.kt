package com.sugerplus.ui.address

import android.content.Intent
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAddressListBinding
import com.sugerplus.util.Enums

class AddressListActivity : BaseActivity<ActivityAddressListBinding>() {

    override fun getViewBinding(): ActivityAddressListBinding {
        return ActivityAddressListBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
        binding.tvAddAddress.setOnClickListener {
            startActivity(
                Intent(this, AddressActivity::class.java)
                    .putExtra(Enums.redirected_from.toString(), Enums.addAddress.toString())
            )
        }

        binding.tvBack.setOnClickListener { finish() }
    }

    override fun observer() {
    }
}