package com.sugerplus.ui.address

import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAdressBinding
import com.sugerplus.response.AddressData
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class AddressActivity : BaseActivity<ActivityAdressBinding>() {
    private lateinit var viewModel: M2ViewModel
    private var address_type = 1
    private var redirected_from = ""
    private var _id = ""

    override fun getViewBinding(): ActivityAdressBinding {
        return ActivityAdressBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included2.btnAction.text = getString(R.string.add_address)

        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        if (redirected_from == Enums.edit.toString()) {
            val address = intent.getStringExtra(Enums.address.toString())
            val data = Gson().fromJson(address, AddressData::class.java)
            binding.edtName.setText(data?.name ?: "")
            binding.edtMobile.setText(data?.mobile_number ?: "")
            binding.edtAddress.setText(data?.address ?: "")
            binding.edtLocality.setText(data?.locality ?: "")
            binding.edtCity.setText(data?.city ?: "")
            binding.edtState.setText(data?.state ?: "")
            _id = data._id ?: ""

            if (data.address_type == 1) {
                binding.rdbHome.isChecked = true
            } else {
                binding.rdbWork.isChecked = true
            }

        }

        binding.radioGroup2.setOnCheckedChangeListener { radioGroup, i ->
            if (binding.rdbHome.isChecked) {
                address_type = 1
            } else {
                address_type = 0
            }
        }

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }

        binding.included2.btnAction.setOnClickListener {
            addAddressApi()
        }
    }

    private fun addAddressApi() {
        val name = binding.edtName.text
        val mobile = binding.edtMobile.text
        val address = binding.edtAddress.text
        val locality = binding.edtLocality.text
        val city = binding.edtCity.text
        val state = binding.edtState.text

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
            params[Enums.address_type.toString()] = address_type
            if (redirected_from == Enums.edit.toString()) {
                params[Enums._id.toString()] = _id
                viewModel.editAddress(sharedPreference.accessToken, params)
            } else viewModel.addAddress(sharedPreference.accessToken, params)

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
        viewModel.editAddressRes.observe(this) {
            showToastMessage(it.message ?: "")
            finish()
        }

    }
}