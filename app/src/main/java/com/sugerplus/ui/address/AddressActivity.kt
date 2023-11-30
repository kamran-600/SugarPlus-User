package com.sugerplus.ui.address

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAdressBinding
import com.sugerplus.util.Enums
import com.sugerplus.util.showToastMessage

class AddressActivity : BaseActivity<ActivityAdressBinding>() {

    override fun getViewBinding(): ActivityAdressBinding {
        return ActivityAdressBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.included2.btnAction.text = getString(R.string.add_address)

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { finish() }

        binding.included2.mainLayout.setOnClickListener {
            addAddressApi()
        }
    }

    private fun addAddressApi() {
        val name = binding.edtName.text.toString().trim()
        val mobile = binding.edtMobile.text.toString().trim()
        val address = binding.edtAddress.text.toString().trim()
        val city = binding.edtCity.text.toString().trim()
        val state = binding.edtState.text.toString().trim()

        if (name.isEmpty()){
            showToastMessage(getString(R.string.plz_enter_name))
        }else if (mobile.isEmpty()){
            showToastMessage(getString(R.string.plz_enter_mobile_number))
        } else if (mobile.length <6 || mobile.length>13){
            showToastMessage(getString(R.string.plz_enter_valid_mobile_number))
        }else if (address.isEmpty()){
            showToastMessage(getString(R.string.plz_enter_address))
        }else if (city.isEmpty()){
            showToastMessage(getString(R.string.plz_enter_city))
        } else if (state.isEmpty()){
            showToastMessage(getString(R.string.plz_enter_state))
        }else {
            val params = HashMap<Any?,Any?>()
           params["name"]= name
           params[Enums.mobile_number.toString()]= mobile
           params[Enums.address.toString()]= address
           params[Enums.locality.toString()]= address
           params[Enums.city.toString()]= address
           params[Enums.state.toString()]= address
           params[Enums.address_type.toString()]= 0
        }
    }

    override fun observer() {

    }
}