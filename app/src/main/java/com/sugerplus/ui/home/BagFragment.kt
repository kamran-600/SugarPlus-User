package com.sugerplus.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.CartAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentBagBinding
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.model.WishQuote
import com.sugerplus.response.AddressData
import com.sugerplus.ui.address.AddressListActivity
import com.sugerplus.ui.order.AddWishQuoteSheet
import com.sugerplus.ui.order.OrderCouponSheet
import com.sugerplus.ui.order.OrderDetailsActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.viewmodel.M2ViewModel

private const val ARG_PARAM1 = "param1"
private const val ARG_PARAM2 = "param2"


class BagFragment : BaseFragment<FragmentBagBinding>(), CartAdapter.CartListener,
    AddWishQuoteSheet.AddWishListener {
    private var param1: String? = null
    private var param2: String? = null
    private lateinit var cartAdapter: CartAdapter
    lateinit var viewModel: M2ViewModel
    lateinit var addressData: AddressData
    private var billingAddress = true
    private lateinit var orderCouponSheet: OrderCouponSheet
    private val TAG = BagFragment::class.java.simpleName
    var delivery_address = ""
    var billing_address = ""
    var promocode_id = ""
    val addWishQuoteSheet: AddWishQuoteSheet by lazy {
        AddWishQuoteSheet.newInstance("gugrueg", "")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let {
            param1 = it.getString(ARG_PARAM1)
            param2 = it.getString(ARG_PARAM2)
        }
    }

    override fun getViewBinding(container: ViewGroup?): FragmentBagBinding {
        return FragmentBagBinding.inflate(layoutInflater, container, false)
    }

    override fun initViews() {
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        cartAdapter = CartAdapter(requireContext())

        binding.included122.btnAction.text = getString(R.string.place_Order)

        orderCouponSheet = OrderCouponSheet.newInstance("ttt")

    }

    override fun onResume() {
        super.onResume()
        viewModel.getCartItem(sharedPreference.accessToken)
    }

    override fun initControl() {
        binding.tvAddAddress.setOnClickListener {
            startActivity(
                Intent(requireContext(), AddressListActivity::class.java)
                    .putExtra(Enums.redirected_from.toString(), Enums.change.toString())
            )
        }
        binding.tvChangeAddress.setOnClickListener {
            startActivity(
                Intent(requireContext(), AddressListActivity::class.java)
                    .putExtra(Enums.redirected_from.toString(), Enums.addAddress.toString())
            )

        }
        val checkedDrawable =
            ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_true)
        val uncheckedDrawable =
            ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_false)
        binding.tvBillingAddress.setOnClickListener {
            if (billingAddress) {
                binding.layoutAddress1.visibility = View.VISIBLE
                binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    uncheckedDrawable,
                    null,
                    null,
                    null
                )
                billingAddress = false
            } else {
                binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    checkedDrawable,
                    null,
                    null,
                    null
                )
                billingAddress = true

                binding.layoutAddress1.visibility = View.GONE
            }
        }

        binding.included122.btnAction.setOnClickListener {
            val total_amount = ""
            val coupon_discount = ""
            val total_mrp = ""
            val discount_on_mrp = ""
            val wishQuote = WishQuote("Laxman", "Rama", "Hello Rama")
            val place_order = Gson().toJson(
                PlaceOrderModel(
                    delivery_address,
                    billing_address,
                    promocode_id,
                    wishQuote,
                    "0",
                    total_amount,
                    coupon_discount,
                    total_mrp,
                    discount_on_mrp
                )
            )

            startActivity(
                Intent(requireContext(), OrderDetailsActivity::class.java)
                    .putExtra(Enums.place_order.toString(), place_order)
            )
        }

        binding.btnApply.setOnClickListener {
            CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
            orderCouponSheet.show(requireActivity().supportFragmentManager, TAG)
        }

        binding.tvAddWish.setOnClickListener {
            CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
            addWishQuoteSheet.setListener(this)
            addWishQuoteSheet.show(requireActivity().supportFragmentManager, TAG)
        }
    }

    override fun observer() {
        viewModel.progress.observe(this) {
            if (it) binding.progressBar1231.visibility = View.VISIBLE
            else binding.progressBar1231.visibility = View.INVISIBLE
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }
        viewModel.cartResponse.observe(this) {
            it.response?.cartData?.let {
                cartAdapter.clearData()
                cartAdapter.setData(it)
                cartAdapter.setListener(this)
                binding.rvCart.adapter = cartAdapter
            }

            it.response?.primaryAddress?.let { address ->
                addressData = address
                val completeAddress =
                    "${address.address},${address.locality}, ${address.city},${address.state}"
                binding.tvName.text = address.name ?: ""
                binding.tvMobile.text = address.mobile_number ?: ""
                binding.tvCompleteAddress.text = completeAddress
                if (address.address_type == 1) {
                    binding.imageView7.setImageDrawable(
                        ContextCompat.getDrawable(
                            requireContext(),
                            R.drawable.ic_home_bg_pnk
                        )
                    )
                } else {
                    binding.imageView7.setImageDrawable(
                        ContextCompat.getDrawable(
                            requireContext(),
                            R.drawable.ic_work_addr
                        )
                    )
                }
            } ?: kotlin.run {
                binding.layoutAddress.visibility = View.INVISIBLE
            }

            it.response?.paymentDetails?.let {
                binding.totalMrp.text = "$${it.totalMrp}"
                binding.tvDiscount.text = "$${it.discountOnMrp}"
                binding.tvCouponDiscount.text = "$${it.couponDiscount}"
                binding.totalFinally.text = "$${it.totalAmount}"
            }
        }


        viewModel.incrementRes.observe(this) {
            it.response?.paymentDetails?.let {
                binding.totalMrp.text = "$${it.totalMrp}"
                binding.tvDiscount.text = "$${it.discountOnMrp}"
                binding.tvCouponDiscount.text = "$${it.couponDiscount}"
                binding.totalFinally.text = "$${it.totalAmount}"
            }
        }

        viewModel.decrementRes.observe(this) {
            it.response?.paymentDetails?.let {
                binding.totalMrp.text = "$${it.totalMrp}"
                binding.tvDiscount.text = "$${it.discountOnMrp}"
                binding.tvCouponDiscount.text = "$${it.couponDiscount}"
                binding.totalFinally.text = "$${it.totalAmount}"
            }
        }

        viewModel.deleteCartRes.observe(this) {
            it.response?.paymentDetails?.let {
                binding.totalMrp.text = "$${it.totalMrp}"
                binding.tvDiscount.text = "$${it.discountOnMrp}"
                binding.tvCouponDiscount.text = "$${it.couponDiscount}"
                binding.totalFinally.text = "$${it.totalAmount}"
            }
        }

        viewModel.placeOrderRes.observe(this) {
        }
    }


    companion object {
        @JvmStatic
        fun newInstance(param1: String, param2: String) =
            BagFragment().apply {
                arguments = Bundle().apply {
                    putString(ARG_PARAM1, param1)
                    putString(ARG_PARAM2, param2)
                }
            }
    }

    override fun onDeleteClick(position: Int, cartId: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums._id.toString()] = cartId
        viewModel.deleteCartItem(sharedPreference.accessToken, params)
        cartAdapter.deleteItem(position)
    }

    override fun minusPlusClick(position: Int, quantity: Int, type: String, cartId: String) {
        cartAdapter.updateCount(position, quantity)
        if (type == Enums.plus.toString()) {
            val params = HashMap<Any?, Any?>()
            params[Enums.cart_id.toString()] = cartId
            viewModel.incrementCartItem(sharedPreference.accessToken, params)
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.cart_id.toString()] = cartId
            viewModel.decrementCartItem(sharedPreference.accessToken, params)
        }
    }

    override fun onSubmit(from: String, to: String, message: String) {
        binding.wishLayout.visibility = View.VISIBLE
        binding.tvFrom.text = from
        binding.tvTo.text = to
        binding.tvMessage.text = message
    }


}