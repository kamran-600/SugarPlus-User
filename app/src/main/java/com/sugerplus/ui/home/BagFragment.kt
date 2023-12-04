package com.sugerplus.ui.home

import android.R.attr
import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import android.util.Log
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


private const val REDIRECTED_FROM = "redirected_from"
private const val PRODUCT_ID = "product_id"
private const val VARIANT_ID = "variant_id"
private const val SIZE = "size"

class BagFragment : BaseFragment<FragmentBagBinding>(), CartAdapter.CartListener,
    AddWishQuoteSheet.AddWishListener {
    private var redirected_from: String? = null
    private var product_id: String = ""
    private var variant_id: String = ""
    private var size: String = ""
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
    val REQUEST_CODE = 12122

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        arguments?.let { bundle ->
            redirected_from = bundle.getString(REDIRECTED_FROM)
            redirected_from?.let {
                if (it == Enums.buy_now.toString()) {
                    product_id = bundle.getString(PRODUCT_ID).toString()
                    variant_id = bundle.getString(VARIANT_ID).toString()
                    size = bundle.getString(SIZE).toString()
                }
            }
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
        Log.e(TAG, "onResume: ${redirected_from}")
        if (redirected_from == Enums.buy_now.toString()) {
            val params = HashMap<Any?, Any?>()
            params[Enums.product_id] = product_id
            params[Enums.varient_id] = variant_id
            params[Enums.quantity] = 1
            params[Enums.size] = size
            viewModel.getBuyNow(sharedPreference.accessToken, params)
        } else {
            viewModel.getCartItem(sharedPreference.accessToken)

        }


    }

    override fun initControl() {
        binding.tvAddAddress.setOnClickListener {
            val intent = Intent(requireContext(), AddressListActivity::class.java)
            intent.putExtra(Enums.redirected_from.toString(), Enums.addAddress.toString())
            startActivityForResult(intent, REQUEST_CODE)

        }
        binding.tvChangeAddress.setOnClickListener {
            val intent = Intent(requireContext(), AddressListActivity::class.java)
            intent.putExtra(Enums.redirected_from.toString(), Enums.change.toString())
            startActivityForResult(intent, REQUEST_CODE)
        }
        val checkedDrawable =
            ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_true)
        val uncheckedDrawable =
            ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_false)
        binding.tvBillingAddress.setOnClickListener {
            if (billingAddress) {
                binding.tvAddAddress.visibility = View.VISIBLE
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
                binding.tvAddAddress.visibility = View.GONE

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

            if (redirected_from ==Enums.buy_now.toString()){
                startActivity(
                    Intent(requireContext(), OrderDetailsActivity::class.java)
                        .putExtra(Enums.place_order.toString(), place_order)
                        .putExtra(Enums.product_id.toString(), product_id)
                        .putExtra(Enums.varient_id.toString(), variant_id)
                        .putExtra(Enums.size.toString(), size)
                        .putExtra(Enums.quantity.toString(), "2")
                        .putExtra(Enums.redirected_from.toString(), redirected_from)
                )
            }else {
                startActivity(
                    Intent(requireContext(), OrderDetailsActivity::class.java)
                        .putExtra(Enums.place_order.toString(), place_order)
                        .putExtra(Enums.redirected_from.toString(), redirected_from)
                )
            }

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

                binding.tvName1.text = address.name ?: ""
                binding.tvMobile1.text = address.mobile_number ?: ""
                binding.tvCompleteAddress1.text = completeAddress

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

        viewModel.buyNowResponse.observe(this) {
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

                binding.tvName1.text = address.name ?: ""
                binding.tvMobile1.text = address.mobile_number ?: ""
                binding.tvCompleteAddress1.text = completeAddress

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

    }


    companion object {
        @JvmStatic
        fun newInstance(redirected: String, product_id: String, variant_id: String, size: String) =
            BagFragment().apply {
                arguments = Bundle().apply {
                    putString(REDIRECTED_FROM, redirected)
                    putString(SIZE, size)
                    putString(VARIANT_ID, variant_id)
                    putString(PRODUCT_ID, product_id)
                    Log.e(TAG, "newInstance: $size, $variant_id, $product_id")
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

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && requestCode == REQUEST_CODE) {
            val str = data?.getStringExtra(Enums.address.toString())
            val addressData: AddressData? = Gson().fromJson(str, AddressData::class.java)
            addressData?.let {
                val completeAddress =
                    "${it.address},${it.locality}, ${it.city},${it.state}"
                binding.tvName1.text = it.name ?: ""
                binding.tvMobile1.text = it.mobile_number ?: ""
                binding.tvCompleteAddress1.text = completeAddress
            }
        }
    }

}