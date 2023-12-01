package com.sugerplus.ui.address

import android.content.Intent
import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.adapter.AddressListAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityAddressListBinding
import com.sugerplus.response.AddressData
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class AddressListActivity : BaseActivity<ActivityAddressListBinding>(),
    AddressListAdapter.AddressListener {
    lateinit var viewModel: M2ViewModel
    lateinit var adapter: AddressListAdapter

    override fun getViewBinding(): ActivityAddressListBinding {
        return ActivityAddressListBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        viewModel.getAddress(sharedPreference.accessToken)
        adapter = AddressListAdapter(this)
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
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }
        viewModel.progress.observe(this) {
            if (it) binding.progressBar23424.visibility = View.VISIBLE
            else binding.progressBar23424.visibility = View.INVISIBLE
        }

        viewModel.getAddressListRes.observe(this) {
            it.response?.let { addressData ->
                adapter.setData(addressData)
                adapter.setListener(this)
                binding.rvAddressList.adapter = adapter

            }
        }

        viewModel.deleteAddressRes.observe(this) {
            showToastMessage(it.message ?: "")
        }

        viewModel.makePrimaryRes.observe(this) {
            showToastMessage(it.message ?: "")
        }

    }

    override fun editAddress(data: AddressData) {
        val address = Gson().toJson(data)
        startActivity(
            Intent(this, AddressActivity::class.java)
                .putExtra(Enums.redirected_from.toString(), Enums.edit.toString())
                .putExtra(Enums.address.toString(), address)
        )
    }

    override fun deleteAddress(position: Int, _id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums._id.toString()] = _id
        viewModel.deleteAddress(sharedPreference.accessToken, params)
        adapter.deleteItem(position)
    }

    override fun makePrimary(id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums._id.toString()] = id
        viewModel.makePrimary(sharedPreference.accessToken, params)
    }


}