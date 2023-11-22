package com.sugerplus.ui.auth


import android.util.Log
import android.util.Patterns
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityUserProfileBinding
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class UserProfileActivity : BaseActivity<ActivityUserProfileBinding>() {

    private lateinit var viewModel :M2ViewModel
    private val TAG :String = UserProfileActivity::class.java.simpleName

    override fun getViewBinding(): ActivityUserProfileBinding {
        return ActivityUserProfileBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included2.btnAction.text = getString(R.string.save)

    }

    override fun initControl() {
        binding.included2.btnAction.setOnClickListener {
            doUpdate()
        }

    }

    private fun doUpdate(){
        val firstName = binding.edtFirstName.text.toString()
        val lastName = binding.edtLastName.text.toString()
        val email = binding.edtEmail.text.toString()
        val mobileNumber = binding.edtMobileNumber.text.toString().trim()
        if (firstName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_first_name))
        } else if (lastName.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_last_name))
        } else if (email.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_email))
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToastMessage(getString(R.string.plz_enter_valid_email))
        } else if (mobileNumber.isEmpty()) {
            showToastMessage(getString(R.string.plz_enter_mobile_number))
        } else if (mobileNumber.length in 7..13) {
            showToastMessage(getString(R.string.plz_enter_valid_mobile_number))
        }  else {
            val params = HashMap<Any?, Any?>()
            params[Enums.first_name.toString()] = firstName
            params[Enums.last_name.toString()] = lastName
            params[Enums.email.toString()] = email
            params[Enums.latitude.toString()] = "28.3444"
            params[Enums.longitude.toString()] = "77.4354"
            params[Enums.device_token.toString()] = "uhiruiur"
            viewModel.doUpdate(params)
        }
    }

    override fun observer() {

        viewModel.progress.observe(this){
            CommonUtils.commonActionButton(binding.included2,it)
        }

        viewModel.error.observe(this){
            Log.e(TAG, "observer: ", )
        }

        viewModel.updateRes.observe(this){
            showToastMessage(it.message?:"Update Success")
        }

    }
}