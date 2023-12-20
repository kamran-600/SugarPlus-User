package com.sugerplus.ui.other

import android.view.View
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.FaqAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityFaqsBinding
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.viewmodel.M7ViewModel

class FaqsActivity : BaseActivity<ActivityFaqsBinding>(){
    private lateinit var viewModel: M7ViewModel
    override fun getViewBinding(): ActivityFaqsBinding {
        return ActivityFaqsBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        setStatusBarTransparentNew()
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
        binding.tvBack.setOnClickListener { onBackPressed() }
    }
    override fun initControl() {
      viewModel.faqApi()
    }
    override fun observer() {
        viewModel.responseFaq.observe(this) {
            binding.rvFaq.adapter = FaqAdapter(it.response)
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressBar1233.visibility = View.VISIBLE
            } else {
                binding.progressBar1233.visibility = View.GONE
            }
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }

    }
}