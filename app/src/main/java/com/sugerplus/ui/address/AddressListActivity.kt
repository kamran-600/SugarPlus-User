package com.sugerplus.ui.address

import android.content.Intent
import android.os.Build
import android.view.View
import androidx.annotation.RequiresApi
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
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
    private var redirected_from = ""
    var aaaaa = """
        Hello Developer This is the moment, dayanand khatik ham us desh ke wasi hai,
        Hello Developer Daya how are you, i am fine, what about, you, i am fine too,
        This is me, I am feeling, klklklkx   
        
        
        
        
        
        
        
        
        
        
        """.trimIndent()



    override fun getViewBinding(): ActivityAddressListBinding {
        return ActivityAddressListBinding.inflate(layoutInflater)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)

        }
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        CommonUtils.changeStatusBar(this@AddressListActivity)
        binding.saveBtn.isVisible = intent.hasExtra("order")
        binding.saveBtn.setOnClickListener {
            finish()
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.getAddress(sharedPreference.accessToken,sharedPreference.language)
        adapter = AddressListAdapter(this)
        adapter.setRedirectedFrom(redirected_from)

    }

    override fun onBillingAddress(data: AddressData) {
        val data = Gson().toJson(data)
        val intent = intent.putExtra(Enums.address.toString(), data)
        setResult(RESULT_OK, intent)
        finish()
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
                binding.rvAddressList.setItemViewCacheSize(addressData.size)
            }
            binding.rvAddressList.adapter?.notifyDataSetChanged()
            if (it.response?.size==0){
                binding.saveBtn.visibility=View.GONE
            }else{
                binding.saveBtn.visibility=View.VISIBLE
            }
        }
        viewModel.deleteAddressRes.observe(this) {
            // showToastMessage(it.message ?: "")

            viewModel.getAddress(sharedPreference.accessToken,sharedPreference.language)
        }

        viewModel.makePrimaryRes.observe(this) {
            // showToastMessage(it.message ?: "")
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
        viewModel.deleteAddress(sharedPreference.accessToken,sharedPreference.language, params)
        adapter.deleteItem(position)
    }

    override fun makePrimary(id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums._id.toString()] = id
        viewModel.makePrimary(sharedPreference.accessToken,sharedPreference.language, params)
    }


}