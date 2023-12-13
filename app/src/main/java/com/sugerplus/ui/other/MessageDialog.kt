package com.sugerplus.ui.other

import android.os.Bundle
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.base.BaseDialogFragment
import com.sugerplus.databinding.FragmentMessageDialogBinding
import com.sugerplus.util.CommonUtils

private const val MESSAGE = "message"
private const val OPEN_FROM = "open_from"


class MessageDialog : BaseDialogFragment<FragmentMessageDialogBinding>() {
    private var message: String? = null
    private var open_from: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            message = it.getString(MESSAGE)
            open_from = it.getString(OPEN_FROM)
        }
    }


    override fun getViewBinding(container: ViewGroup?): FragmentMessageDialogBinding {
        return FragmentMessageDialogBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        binding.tvMessage.text = getString(R.string.login_first)

    }

    override fun initControl() {
        binding.btnOkay.setOnClickListener {
            CommonUtils.logoutUser(requireContext())
        }

        binding.imgClose.setOnClickListener {
            dismiss()
        }

        binding.mainLayout1222.setOnClickListener {
            dismiss()
        }
    }

    override fun observer() {
    }

    companion object {
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            MessageDialog().apply {
                arguments = Bundle().apply {
                    putString(MESSAGE, param1)
                    putString(OPEN_FROM, param2)
                }
            }
    }
}