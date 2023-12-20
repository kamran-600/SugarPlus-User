package com.sugerplus.ui.other

import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityContactUsFormBinding
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M7ViewModel

class ContactUsFormActivity : BaseActivity<ActivityContactUsFormBinding>(), View.OnClickListener {
    private lateinit var viewModel: M7ViewModel
    override fun getViewBinding(): ActivityContactUsFormBinding {
        return ActivityContactUsFormBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
    }
    override fun initControl() {
        binding.tvBack.setOnClickListener(this)
        binding.buttonSend.setOnClickListener(this)
    }

    override fun observer() {
        viewModel.responseContactUS.observe(this){
showToastMessage(it.message.toString())
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressbar.visibility = View.VISIBLE
            } else {
                binding.progressbar.visibility = View.GONE
            }
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }

    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.tv_back -> {
                onBackPressed()
            }
            R.id.buttonSend -> {
                if (binding.edtName.text.toString().isNullOrEmpty()) {
                    showToastMessage("Please enter name")
                } else if (binding.edtEmail.text.toString().isNullOrEmpty()) {
                    showToastMessage("Please enter email")
                } else if (binding.edtContactUs.text.toString().isNullOrEmpty()) {
                    showToastMessage("Please enter contact us")
                } else if (binding.edtMessage.text.toString().isNullOrEmpty()){
                    showToastMessage("Please enter message")
                }else{
                    viewModel.submitContact(
                        access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                        full_name =binding.edtName.text.toString(),
                        email = binding.edtEmail.text.toString(),
                        contact_number = binding.edtContactUs.text.toString(),
                        message = binding.edtMessage.text.toString())
                }
            }
        }

    }
}