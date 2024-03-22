package com.sugerplus.ui.order

import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.CancelOrderItemLayoutBinding
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

class OrderCancelSheet : BaseBottomSheetFragment<CancelOrderItemLayoutBinding>() {
    lateinit var viewModel: M2ViewModel
    private var orderId: String = ""
    private var reason = ""
    private lateinit var listenerCancel: CancelOrderListener
    override fun getViewBinding(container: ViewGroup?): CancelOrderItemLayoutBinding {
        return CancelOrderItemLayoutBinding.inflate(layoutInflater, container, false)
    }
    fun setId(id: String) {
        orderId = id
    }fun setListener(litt: CancelOrderListener) {
        listenerCancel = litt
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
    }

    override fun initControl() {
        binding.dicardBtn.setOnClickListener {
            dismiss()
        }

        binding.cancelOrderBtn.setOnClickListener {
            if (binding.rb5.isChecked) {
                reason = binding.edtComment.text.toString().trim()
            }
            if (reason.isEmpty()) {
                requireContext().showToastMessage(getString(R.string.plz_write_cancellation_reason))
            } else {
                val params = HashMap<Any?, Any?>()
                params[Enums.order_id.toString()] = orderId
                params[Enums.cancle_reason.toString()] = reason
                viewModel.cancelOrder(sharedPreference.accessToken,sharedPreference.language, params)
            } }
        binding.radioGroup3.setOnCheckedChangeListener { radioGroup, checkedId ->
            when (checkedId) {
                binding.rb1.id -> {
                    reason = binding.rb1.text.toString()
                    binding.edtComment.visibility = View.GONE
                }

                binding.rb2.id -> {
                    reason = binding.rb2.text.toString()
                    binding.edtComment.visibility = View.GONE

                }

                binding.rb3.id -> {
                    reason = binding.rb3.text.toString()
                    binding.edtComment.visibility = View.GONE
                }

                binding.rb4.id -> {
                    reason = binding.rb4.text.toString()
                    binding.edtComment.visibility = View.GONE
                }

                binding.rb5.id -> {
                    reason = binding.edtComment.text.toString()
                    binding.edtComment.visibility = View.VISIBLE
                }
            }
        }
    }

    override fun observer() {
        viewModel.progress.observe(this) {
            binding.progressBar233.isVisible = it
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }
        viewModel.cancelOrderRes.observe(this) {
            listenerCancel.onCancelSuccess()
            dismiss()
        }
    }

    companion object {
        fun newInstance() = OrderCancelSheet().apply {
            arguments = Bundle().apply {
                putString("id", "")
            }
        }
    }

    interface CancelOrderListener {
        fun onCancelSuccess()
    }
}