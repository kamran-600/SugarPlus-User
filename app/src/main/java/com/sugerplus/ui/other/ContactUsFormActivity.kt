package com.sugerplus.ui.other

import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Handler
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.core.view.isVisible
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityContactUsFormBinding
import com.sugerplus.databinding.LayoutChangepasswordBinding
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M7ViewModel

class ContactUsFormActivity : BaseActivity<ActivityContactUsFormBinding>(), View.OnClickListener {
    private lateinit var viewModel: M7ViewModel
    override fun getViewBinding(): ActivityContactUsFormBinding {
        return ActivityContactUsFormBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        setStatusBarTransparentNew()
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
    }

    override fun initControl() {
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)
        }
        binding.tvBack.setOnClickListener(this)
        binding.buttonSend.setOnClickListener(this)
    }

    override fun observer() {
        viewModel.responseContactUS.observe(this) {
          //  showToastMessage(it.message.toString())
            passwordChangeDialog()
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
                    showToastMessage(getString(R.string.please_enter_name))
                } else if (binding.edtEmail.text.toString().isNullOrEmpty()) {
                    showToastMessage(getString(R.string.please_enter_email))
                } else if (binding.edtContactUs.text.toString().isNullOrEmpty()) {
                    showToastMessage(getString(R.string.please_enter_contact_us))
                }else if  ((binding.edtContactUs.text.toString().length < 8) && (binding.edtContactUs.text.toString().length < 16)) {
                    showToastMessage(getString(R.string.please_enter_contact_minimum_8_maximum_16))
                    } else if (binding.edtMessage.text.toString().isNullOrEmpty()) {
                    showToastMessage(getString(R.string.please_enter_message))
                } else {
                    viewModel.submitContact(
                        access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                        sharedPreference.language,
                        full_name = binding.edtName.text.toString(),
                        email = binding.edtEmail.text.toString(),
                        contact_number = binding.edtContactUs.text.toString(),
                        message = binding.edtMessage.text.toString()
                    )
                }
            }
        }

    }
    private fun passwordChangeDialog() {
        val binding = LayoutChangepasswordBinding.inflate(layoutInflater)
        val myBuilder = AlertDialog.Builder(this, 0).create()
        myBuilder.setCanceledOnTouchOutside(false)
        myBuilder.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        binding.tvLogin.visibility=View.GONE
        binding.tvPaswordChangeSucessfully.text= getString(R.string.message_sent_successfully)
        binding.tvPaswordChangeSucessfully.setPadding(0,0,0,120)
        myBuilder.apply {
            setView(binding.root)
            setCancelable(false)
        }.show()
        Handler().postDelayed({
            myBuilder.dismiss()
            onBackPressed()
        },3000)
        myBuilder.setCancelable(true)
        myBuilder.show()
        myBuilder.lifecycle.addObserver(LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_DESTROY) {
                onVisibity(false)
            }
            if (event == Lifecycle.Event.ON_RESUME) {
                Handler().postDelayed({
                    onVisibity(true)
                }, 10)
            }
        })
    }

    private fun onVisibity(boo: Boolean) {
        binding.vv.isVisible = boo
    }
}