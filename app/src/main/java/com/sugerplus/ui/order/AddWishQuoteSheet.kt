package com.sugerplus.ui.order

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.sugerplus.R
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.databinding.FragmentAddWishQuoteSheetBinding
import com.sugerplus.util.showToastMessage

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class AddWishQuoteSheet : BaseBottomSheetFragment<FragmentAddWishQuoteSheetBinding>() {
    // TODO: Rename and change types of parameters
    private var param1: String? = null
    private var param2: String? = null
    lateinit var listenerWish: AddWishListener

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    fun setListener(listerWish: AddWishListener) {
        listenerWish = listerWish

    }

    override fun getViewBinding(container: ViewGroup?): FragmentAddWishQuoteSheetBinding {
        return FragmentAddWishQuoteSheetBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
    }

    override fun initControl() {
        binding.included2.btnAction.text = getString(R.string.submit)
        binding.included2.btnAction.setOnClickListener {
            val from = binding.edtFrom.text.toString().trim()
            val to = binding.edtTo.text.toString().trim()
            val message = binding.edtMessage.text.toString().trim()

            if (from.isEmpty()) {
                requireContext().showToastMessage(getString(R.string.plz_enter_send_name))
            } else if (to.isEmpty()) {
                requireContext().showToastMessage(getString(R.string.plz_enter_receiver_name))
            } else if (message.isEmpty()) {
                requireContext().showToastMessage(getString(R.string.plz_write_something))
            } else {
                listenerWish.onSubmit(from, to, message)
                dismiss()
            }
        }

        binding.tvBack.setOnClickListener {
            dismiss()
        }
    }

    override fun observer() {
    }

    companion object {
        /**
         * Use this factory method to create a new instance of
         * this fragment using the provided parameters.
         *
         * @param param1 Parameter 1.
         * @param param2 Parameter 2.
         * @return A new instance of fragment AddWishQuoteSheet.
         */
        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            AddWishQuoteSheet().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    interface AddWishListener {
        fun onSubmit(from: String, to: String, message: String)
    }
}