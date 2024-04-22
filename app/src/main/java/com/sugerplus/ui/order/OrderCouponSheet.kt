package com.sugerplus.ui.order

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.CouponAdapter
import com.sugerplus.base.BaseBottomSheetFragment
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentOrderCouponSheetBinding
import com.sugerplus.response.CouponData
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel

// TODO: Rename parameter arguments, choose names that match
// the fragment initialization parameters, e.g. ARG_ITEM_NUMBER
private const val CATEGORY = "category"
private const val SUB_CATEGORY = "sub_category"

class OrderCouponSheet : BaseBottomSheetFragment<FragmentOrderCouponSheetBinding>(),
    CouponAdapter.CouponListener {
    private var category: ArrayList<String>? = null
    private var sub_category: ArrayList<String>? = null
    lateinit var viewModel: M2ViewModel
    lateinit var adapter: CouponAdapter
    private val TAG = OrderCouponSheet::class.java.simpleName
    lateinit var listener: CouponSheetListener
    lateinit var couponData: ArrayList<CouponData>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            category = it.getStringArrayList(CATEGORY)
            sub_category = it.getStringArrayList(SUB_CATEGORY)
        }
    }

    fun setSheetListener(lieee: CouponSheetListener) {
        listener = lieee
    }

    override fun getViewBinding(container: ViewGroup?): FragmentOrderCouponSheetBinding {
        return FragmentOrderCouponSheetBinding.inflate(layoutInflater, container, false)
    }

    @SuppressLint("UseCompatLoadingForDrawables")
    override fun initViews() {
        if (sharedPreference.language=="ar"){
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(R.drawable.pink_arrow),null)
        }
        viewModel = ViewModelProvider(requireActivity())[M2ViewModel::class.java]
        val params = HashMap<Any?, Any?>()
        params[Enums.category.toString()] = category
        params[Enums.sub_category.toString()] = sub_category
        viewModel.getCoupon(sharedPreference.accessToken, sharedPreference.language,params)

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener { dismiss() }

        binding.btnApply12.setOnClickListener {
            val promocode = binding.edtCouponCode.text.toString().trim()
            if (this::couponData.isInitialized) {
                couponData.forEach {
                    if (it.promocode.toString() == promocode) {
                        listener.onApply1(
                            it.discount ?: 0,
                            promocode,
                            promocode_id = it._id ?: ""
                        )
                        dismiss()
                        return@setOnClickListener } } }
            requireContext().showToastMessage(getString(R.string.coupon_code_is_not_match))
        }
    }
    override fun observer() {
        viewModel.progress.observe(this) {
            if (it) binding.progressBar2323.visibility = View.VISIBLE
            else binding.progressBar2323.visibility = View.INVISIBLE
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }

        viewModel.getCouponRes.observe(this) {
            it.response?.let {
                couponData = it
                adapter = CouponAdapter(requireContext(), it)
                adapter.setListener(this)
                binding.rvCoupon.adapter = adapter
            }
        }
    }

    companion object {

        // TODO: Rename and change types and number of parameters
        @JvmStatic
        fun newInstance(category: ArrayList<String>, sub_category: ArrayList<String>) =
            OrderCouponSheet().apply {
                arguments = Bundle().apply {
                    putStringArrayList(CATEGORY, category)
                    putStringArrayList(SUB_CATEGORY, sub_category)
                }
            }
    }

    override fun onApply(discount: Int, code: String, id: String) {
        listener.onApply1(discount, code, promocode_id = id)
        dismiss()

    }

    interface CouponSheetListener {
        fun onApply1(discount: Int, code: String, promocode_id: String)
    }
}