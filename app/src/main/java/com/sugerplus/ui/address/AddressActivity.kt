package com.sugerplus.ui.address

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAdressBinding
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class AddressActivity : BaseActivity<ActivityAdressBinding>() {
    private lateinit var viewModel: M2ViewModel

    override fun getViewBinding(): ActivityAdressBinding {
        return ActivityAdressBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included2.btnAction.text = getString(R.string.add_address)

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }

        binding.included2.btnAction.setOnClickListener {
            addAddressApi()
        }
    }

    private fun addAddressApi() {
        val name = binding.edtName.text.toString().trim()
        val mobile = binding.edtMobile.text.toString().trim()
        val address = binding.edtAddress.text.toString().trim()
        val locality = binding.edtLocality.text.toString().trim()
        val city = binding.edtCity.text.toString().trim()
        val state = binding.edtState.text.toString().trim()

        if (name.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_name))
        } else if (mobile.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_mobile_number))
        } else if (mobile.length < 6 || mobile.length > 13) {
            showToastMessage(getString(R.string.plz_enter_valid_mobile_number))
        } else if (address.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_address))
        } else if (locality.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_locality))
        } else if (city.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_city))
        } else if (state.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_state))
        } else {
            val params = HashMap<Any?, Any?>()
            params["name"] = name
            params[Enums.mobile_number.toString()] = mobile
            params[Enums.address.toString()] = address
            params[Enums.locality.toString()] = locality
            params[Enums.city.toString()] = city
            params[Enums.state.toString()] = state
            params[Enums.address_type.toString()] = 0
            viewModel.addAddress(sharedPreference.accessToken, params)

        }
    }

    override fun observer() {
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }
        viewModel.progress.observe(this) {
            CommonUtils.commonActionButton(binding.included2, it)
        }
        viewModel.addAddressRes.observe(this) {
            showToastMessage(it.message ?: "")
            finish()
        }

    }
}