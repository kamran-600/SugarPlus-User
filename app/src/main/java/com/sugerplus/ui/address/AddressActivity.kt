package com.sugerplus.ui.address

import android.annotation.SuppressLint
import android.os.Build
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModelProvider
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.RegionAdapter
import com.sugerplus.adapter.stateListAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAdressBinding
import com.sugerplus.response.AddressData
import com.sugerplus.response.CityListResponse
import com.sugerplus.response.regionList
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
    private var TAG = AddressActivity::class.java.simpleName
    val list = ArrayList<regionList>()
    val cityList=ArrayList<String>()

    override fun getViewBinding(): ActivityAdressBinding {
        return ActivityAdressBinding.inflate(layoutInflater)
    }

    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(this, sharedPreference.language)
        viewModel.stateListTestApi(access_token = sharedPreference.accessToken)
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        list.add(regionList(getString(R.string.western_region)))
        list.add(regionList(getString(R.string.central_region)))
        list.add(regionList(getString(R.string.northern_region)))
        list.add(regionList(getString(R.string.eastern_region)))
        list.add(regionList(getString(R.string.southern_region)))
        binding.rvRegion.adapter = RegionAdapter(list, object : RegionAdapter.state {
            override fun statename(name: String) {
                binding.edtState.text = name
                binding.rvRegion.visibility=View.GONE
            }
        })
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )
        }
        binding.edtCity.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {}
            @SuppressLint("DefaultLocale")
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                val searchText = p0.toString().toLowerCase().trim()
                if (searchText.isEmpty()) {
                    cityList.clear()
                    viewModel.stateListTestApi(access_token = sharedPreference.accessToken)
                    binding.rvcity.visibility = View.GONE
                }else{
                    val filteredList = cityList.filter { city ->
                        city.toLowerCase().startsWith(searchText)
                    }
                    updateRecyclerView(filteredList)
                }
            }
            override fun afterTextChanged(p0: Editable?) {
            }
        })
        

        /*
         binding.edtCity.setOnClickListener {
                    if (binding.rvcity.visibility == View.VISIBLE) {
                        binding.rvcity.visibility = View.GONE
                    } else {
                        binding.rvcity.visibility = View.VISIBLE
                    }
                }
        */
        binding.edtState.setOnClickListener {
            if (binding.rvRegion.visibility == View.VISIBLE) {
                binding.rvRegion.visibility = View.GONE
            } else {
                binding.rvRegion.visibility = View.VISIBLE
            }
        }
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included2.btnAction.text = getString(R.string.add_address)
        CommonUtils.changeStatusBar(this@AddressActivity)

        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        if (redirected_from == Enums.edit.toString()) {
            val address = intent.getStringExtra(Enums.address.toString())
            val data = Gson().fromJson(address, AddressData::class.java)
            binding.edtName.setText(data?.name ?: "", TextView.BufferType.EDITABLE)
            binding.edtMobile.setText(data?.mobile_number ?: "", TextView.BufferType.EDITABLE)
            binding.edtAddress.setText(data?.address ?: "", TextView.BufferType.EDITABLE)
            binding.edtLocality.setText(data?.locality ?: "", TextView.BufferType.EDITABLE)
            binding.edtCity.setText(data?.city ?: "", TextView.BufferType.EDITABLE)
            binding.edtState.setText(data?.state ?: "", TextView.BufferType.EDITABLE)
            binding.edtPincode.setText(data?.pincode ?: "", TextView.BufferType.EDITABLE)
            _id = data._id ?: ""

            if (data.address_type == 1) {
                binding.rdbHome.isChecked = true
            } else if (data.address_type == 0) {
                binding.rbdOther.isChecked = true
            } else {
                binding.rdbWork.isChecked = true
            }

        }

        binding.radioGroup2.setOnCheckedChangeListener { radioGroup, i ->
            if (binding.rdbHome.isChecked) {
                address_type = 1
            } else if (binding.rbdOther.isActivated) {
                address_type = 2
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
    private fun updateRecyclerView(filteredList: List<String>) {
        if (filteredList.isEmpty()) {
            binding.rvcity.visibility = View.GONE
        } else {
            binding.rvcity.visibility = View.VISIBLE
            cityList.clear()
            cityList.addAll(filteredList)
            (binding.rvcity.adapter as? stateListAdapter)?.notifyDataSetChanged()

        }
    }

    private fun addAddressApi() {
        val name = binding.edtName.text.toString().trim()
        val mobile = binding.edtMobile.text.toString().trim()
        val address = binding.edtAddress.text.toString().trim()
        val locality = binding.edtLocality.text.toString().trim()
        val city = binding.edtCity.text.toString().trim()
        val state = binding.edtState.text.toString().trim()
        val pincode = binding.edtPincode.text.toString().trim()

        if (name.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_name))
        } else if (mobile.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_mobile_number))
        } else if (mobile.length < 6 || mobile.length > 16) {
            showToastMessage(getString(R.string.plz_enter_valid_mobile_number))
        } else if (address.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_address))
        } else if (locality.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_locality))
        } else if (city.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_city))
        } else if (state.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_region))
        } else if (pincode.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_pincode))
        } else {
            val params = HashMap<Any?, Any?>()
            params["name"] = name
            params[Enums.mobile_number.toString()] = mobile
            params[Enums.address.toString()] = address
            params[Enums.locality.toString()] = locality
            params[Enums.city.toString()] = city
            params[Enums.state.toString()] = state
            params[Enums.address_type.toString()] = address_type.toString()
            params[Enums.pincode.toString()] = pincode
            params[Enums._id.toString()] = _id
            Log.e(TAG, "addAddressApi: ${redirected_from} ")
            if (redirected_from == Enums.edit.toString()) {
                viewModel.editAddress(
                    sharedPreference.accessToken,
                    sharedPreference.language,
                    params
                )
            } else {
                viewModel.addAddress(
                    sharedPreference.accessToken,
                    sharedPreference.language,
                    params
                )
            }

        }
    }

    override fun observer() {
        viewModel.stateListResponse.observe(this) {
            cityList.addAll(it.response.map { it.name })
           // (binding.rvcity.adapter as stateListAdapter).notifyDataSetChanged()
            binding.rvcity.adapter = stateListAdapter(cityList, object : stateListAdapter.state {
                override fun statename(name: String) {
                    binding.edtCity.setText(name)
                    binding.edtCity.setSelection(name.length)
                    binding.rvcity.visibility = View.GONE
                }
            })
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }
        viewModel.progress.observe(this) {
            CommonUtils.commonActionButton(binding.included2, it)
        }
        viewModel.addAddressRes.observe(this) {
            //showToastMessage(it.message ?: "")
            finish()
        }
        viewModel.editAddressRes.observe(this) {
            //   showToastMessage(it.message ?: "")
            finish()
        }
    }
}