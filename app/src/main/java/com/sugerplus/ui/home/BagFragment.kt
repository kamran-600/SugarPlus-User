package com.sugerplus.ui.home

import android.app.Activity.RESULT_OK
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.adapter.CartAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentBagBinding
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.model.WishQuote
import com.sugerplus.response.AddressData
import com.sugerplus.response.CartData
import com.sugerplus.response.PaymentDetails
import com.sugerplus.ui.address.AddressListActivity
import com.sugerplus.ui.order.AddWishQuoteSheet
import com.sugerplus.ui.order.OrderCouponSheet
import com.sugerplus.ui.order.OrderDetailsActivity
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel
import java.util.ArrayList
import kotlin.math.roundToInt


private const val REDIRECTED_FROM = "redirected_from"
private const val PRODUCT_ID = "product_id"
private const val VARIANT_ID = "variant_id"
private const val SIZE = "size"

class BagFragment : BaseFragment<FragmentBagBinding>(), CartAdapter.CartListener,
    AddWishQuoteSheet.AddWishListener, OrderCouponSheet.CouponSheetListener {
    private var redirected_from: String? = null
    private var product_id: String = ""
    private var variant_id: String = ""
    private var size: String = ""
    private lateinit var cartAdapter: CartAdapter
    lateinit var viewModel: M2ViewModel
    lateinit var addressData: AddressData
    private var billingAddress = false
    private var addAddressClick = false
    private lateinit var orderCouponSheet: OrderCouponSheet
    private val TAG = BagFragment::class.java.simpleName
    var delivery_address = ""
    var billing_address = ""
    var promocode_id = ""
    lateinit var categoryList: List<String>
    lateinit var subCategory: List<String>
    private var discountAmount: Double = 0.0
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(TAG, getString(R.string.login_first))
    }

    val addWishQuoteSheet: AddWishQuoteSheet by lazy {
        AddWishQuoteSheet.newInstance("gugrueg")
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

        val uncheckedDrawable =
            ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_false)
        binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
            uncheckedDrawable,
            null,
            null,
            null
        )

        binding.tvAddAddress.visibility = View.GONE
        binding.tvChangeA.isVisible = false
        binding.tvAddAddress.isVisible = true
        binding.layoutAddress1.isVisible = false
        if (!SharedPreferenceUtil.getInstance(requireContext()).isLogin) {
            binding.layoutAddress1.isVisible = false
            binding.layoutAddress.isVisible = false
            binding.tvAddAddress2.isVisible = true
            binding.tvChangeAddress.isVisible = false
        }


    }

    override fun onResume() {
        super.onResume()
        if (redirected_from == Enums.buy_now.toString()) {
            val params = HashMap<Any?, Any?>()
            params[Enums.product_id.toString()] = product_id
            params[Enums.varient_id.toString()] = variant_id
            if ((activity as HomeActivity).buNow) {
                params[Enums.quantity.toString()] = 1
            } else {
                params[Enums.quantity.toString()] = 0
            }
            params[Enums.size.toString()] = size
            /*   params[Enums.device_token.toString()] = sharedPreference.deviceToken*/

            viewModel.getBuyNow(sharedPreference.accessToken, params)

        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums.device_token.toString()] = sharedPreference.deviceToken
            viewModel.getCartItem(sharedPreference.accessToken, params)


        }

    }


    override fun initControl() {

        binding.tvAddAddress.setOnClickListener {
            addAddressClick = true
            if (sharedPreference.isLogin) {
                val intent = Intent(requireContext(), AddressListActivity::class.java)
                intent.putExtra(Enums.redirected_from.toString(), Enums.addAddress.toString())
                startActivityForResult(intent, 111)
            } else {
                CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
                messageDialog.show(requireActivity().supportFragmentManager, TAG)
            }

        }

        binding.tvAddAddress2.setOnClickListener {
            addAddressClick = true
            if (sharedPreference.isLogin) {
                val intent = Intent(requireContext(), AddressListActivity::class.java)
                /* intent.putExtra(Enums.redirected_from.toString(), Enums.change.toString())*/
                intent.putExtra("order", "order")
                startActivityForResult(intent, 121)
            } else {
                CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
                messageDialog.show(requireActivity().supportFragmentManager, TAG)
            }


        }
        binding.tvChangeAddress.setOnClickListener {
            if (sharedPreference.isLogin) {
                val intent = Intent(requireContext(), AddressListActivity::class.java)
                intent.putExtra(Enums.redirected_from.toString(), Enums.change.toString())
                intent.putExtra("order", "order")
                startActivityForResult(intent, REQUEST_CODE)
            } else {
                CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
                messageDialog.show(requireActivity().supportFragmentManager, TAG)
            }

        }
        binding.tvChangeA.setOnClickListener {
            if (sharedPreference.isLogin) {

                val intent = Intent(requireContext(), AddressListActivity::class.java)
                intent.putExtra(Enums.redirected_from.toString(), Enums.addAddress.toString())
                startActivityForResult(intent, 111)
            } else {
                CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
                messageDialog.show(requireActivity().supportFragmentManager, TAG)
            }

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
                binding.tvAddAddress.isVisible = true
                binding.tvChangeA.isVisible = false
                binding.layoutAddress1.isVisible = false
                billingAddress = false
            } else {
                binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    checkedDrawable,
                    null,
                    null,
                    null
                )

                binding.tvName1.text = binding.tvName.text.toString()
                binding.tvMobile1.text = binding.tvMobile.text.toString()
                binding.tvCompleteAddress1.text = binding.tvCompleteAddress.text.toString()
                binding.tvAddAddress.isVisible = false
                binding.tvChangeA.isVisible = true
                binding.layoutAddress1.isVisible = true
                billing_address = delivery_address
                billingAddress = true


            }
        }

        binding.included122.btnAction.setOnClickListener {

            val total_amount = binding.totalFinally.text.toString().trim().replace("$", "")
            val coupon_discount =
                binding.tvCouponDiscount.text.toString().trim().split("-")[1].replace("$", "")
            val discount_on_mrp =
                binding.tvDiscount.text.toString().split("-")[1].replace("$", "")
            val total_mrp = binding.totalMrp.text.toString().trim().replace("$", "")

            val tvFrom = binding.tvFrom.text.toString().trim()
            val tvTo = binding.tvTo.text.toString().trim()
            val message = binding.tvMessage.text.toString().trim()
            val wishQuote = WishQuote(tvFrom, tvTo, message)
            val place_order = Gson().toJson(
                PlaceOrderModel(
                    delivery_address = delivery_address,
                    billing_address = billing_address,
                    promocode_id = promocode_id,
                    wish_quote = wishQuote,
                    "0",
                    total_amount = total_amount,
                    coupon_discount = coupon_discount,
                    total_mrp = total_mrp,
                    discount_on_mrp = discount_on_mrp,
                    varient_id = variant_id,
                    size = size,
                    product_id = product_id,
                    quantity = cartAdapter.quantity()
                )
            )

            if (!sharedPreference.isLogin) {
                CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
                messageDialog.show(requireActivity().supportFragmentManager, TAG)
                return@setOnClickListener
            }
            if (billing_address.isEmpty()) {
                requireContext().showToastMessage(getString(R.string.plz_choose_billing_address))
                return@setOnClickListener
            }
            if (!binding.layoutAddress1.isVisible) {
                requireContext().showToastMessage(getString(R.string.plz_choose_billing_address))
                return@setOnClickListener
            }
            if (!delivery_address.isNullOrEmpty() && delivery_address != "null") {
                if (redirected_from == Enums.buy_now.toString()) {
                    startActivity(
                        Intent(requireContext(), OrderDetailsActivity::class.java)
                            .putExtra(Enums.place_order.toString(), place_order)
                            .putExtra(Enums.redirected_from.toString(), redirected_from)
                    )
                } else {
                    startActivity(
                        Intent(requireContext(), OrderDetailsActivity::class.java)
                            .putExtra(Enums.place_order.toString(), place_order)
                            .putExtra(Enums.redirected_from.toString(), redirected_from)
                    )

                }
            } else {
                Toast.makeText(
                    requireContext(),
                    getString(R.string.please_select_delivery_address),
                    Toast.LENGTH_SHORT
                ).show()
            }

        }

        binding.btnApply.setOnClickListener {
            val text = binding.btnApply.text.toString().trim().lowercase()
            val promocode = binding.edtPromocode.text.toString().trim()
            if (promocode.isNotEmpty() && text == Enums.apply.toString()) {
                applyPromocodeApi(promocode)
            } else if (text == Enums.remove.toString()) {
                var total = binding.totalFinally.text.toString().replace("$", "").toDouble()
                total += discountAmount
                binding.btnApply.text = getString(R.string.apply)
                binding.edtPromocode.setText("", TextView.BufferType.EDITABLE)
                binding.tvCouponDiscount.text = "0"
                promocode_id = ""
                binding.totalFinally.text = "$$total"

            } else {
                CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
                orderCouponSheet.show(requireActivity().supportFragmentManager, TAG)
            }

        }

        binding.tvAddWish.setOnClickListener {
            CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
            addWishQuoteSheet.setListener(this)
            addWishQuoteSheet.show(requireActivity().supportFragmentManager, TAG)
        }

    }

    private fun applyPromocodeApi(promocode: String) {
        if (this::categoryList.isInitialized && this::subCategory.isInitialized) {
            val params = HashMap<Any?, Any?>()
            params[Enums.category.toString()] = categoryList
            params[Enums.sub_category.toString()] = subCategory
            params[Enums.promocode.toString()] = promocode
            viewModel.applyPromocode(sharedPreference.accessToken, params)
        }
    }

    override fun observer() {
        viewModel.progress.observe(this) {
            binding.progressBar1231.isVisible = it
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }
        viewModel.cartResponse.observe(this) {
            it.response?.cartData?.let {
                if (it.isEmpty()) {
                    binding.emptyBag.mainLayout.visibility = View.VISIBLE
                    binding.itemLayout.visibility = View.GONE
                    return@observe
                }
                cartAdapter.clearData()
                cartAdapter.setData(it)
                cartAdapter.setListener(this)
                binding.rvCart.adapter = cartAdapter
                categoryList = getModify1(it)
                subCategory = getModify2(it)
                orderCouponSheet = OrderCouponSheet.newInstance(getModify1(it), getModify2(it))
                orderCouponSheet.setSheetListener(this)
            } ?: kotlin.run {
                binding.emptyBag.mainLayout.visibility = View.VISIBLE
                binding.itemLayout.visibility = View.GONE
                return@observe
            }

            it.response?.primaryAddress?.let { address ->


                binding.layoutAddress.visibility = View.VISIBLE
                binding.constraintLayout5.visibility = View.VISIBLE
                delivery_address = address._id ?: ""
                billing_address = address._id ?: ""
                addressData = address
                if (address._id != null) {

                    binding.tvAddAddress2.isVisible = false
                    binding.tvChangeAddress.isVisible = true
                    val completeAddress =
                        "${address.address},${address.locality}, ${address.city},${address.state}"

                    binding.tvName.text = address.name ?: ""
                    binding.tvMobile.text = address.mobile_number ?: ""
                    binding.tvCompleteAddress.text = completeAddress
                    if (billingAddress) {
                        binding.tvChangeA.isVisible = true
                        binding.tvAddAddress.isVisible = false
                        binding.layoutAddress1.isVisible = true
                        billing_address = address._id ?: ""
                        val completeAddress =
                            "${address.address},${address.locality}, ${address.city},${address.state}"
                        binding.tvName1.text = address.name ?: ""
                        binding.tvMobile1.text = address.mobile_number ?: ""
                        binding.tvCompleteAddress1.text = completeAddress
                    } else {
                        binding.tvChangeA.isVisible = false
                        binding.tvAddAddress.isVisible = true
                    }
                    if (!addAddressClick) {
                        binding.tvName1.text = address.name ?: ""
                        binding.tvMobile1.text = address.mobile_number ?: ""
                        binding.tvCompleteAddress1.text = completeAddress
                    }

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
                }


            } ?: kotlin.run {
                binding.layoutAddress.isVisible = false
                binding.layoutAddress1.isVisible = false

                //    binding.tvChangeAddress.text= getString(R.string.add_address)
                binding.tvAddAddress2.isVisible = true
                binding.tvAddAddress.isVisible = true
                binding.tvChangeAddress.isVisible = false
                delivery_address = ""
                billing_address = ""
            }

            it.response?.paymentDetails?.let {
                setPaymentData(it)
            }
        }

        viewModel.incrementRes.observe(this) {
            it.response?.paymentDetails?.let {
                setPaymentData(it)
            }
        }

        viewModel.decrementRes.observe(this) {
            it.response?.paymentDetails?.let {
                setPaymentData(it)
            }
        }

        viewModel.deleteCartRes.observe(this) {
            it.response?.paymentDetails?.let {
                setPaymentData(it)
            }
        }

        viewModel.buyNowResponse.observe(this) {
            delivery_address = it.response?.primaryAddress?._id.toString()
            billing_address = it.response?.primaryAddress?._id.toString()
            it.response?.cartData?.let {
                cartAdapter.clearData()
                cartAdapter.setData(it)
                cartAdapter.setListener(this)
                binding.rvCart.adapter = cartAdapter
                categoryList = getModify1(it)
                subCategory = getModify2(it)
                orderCouponSheet = OrderCouponSheet.newInstance(getModify1(it), getModify2(it))
                orderCouponSheet.setSheetListener(this)
                if (it.isNullOrEmpty()) {
                    binding.emptyBag.mainLayout.visibility = View.VISIBLE
                    binding.itemLayout.visibility = View.GONE

                }
            }

            it.response?.primaryAddress?.let { address ->
                binding.tvAddAddress2.isVisible = false
                binding.tvChangeAddress.isVisible = true
                if (address._id != null) {
                    addressData = address
                    binding.layoutAddress.isVisible = true
                    val completeAddress =
                        "${address.address},${address.locality}, ${address.city},${address.state}"
                    binding.tvName.text = address.name ?: ""
                    binding.tvMobile.text = address.mobile_number ?: ""
                    binding.tvCompleteAddress.text = completeAddress

                    if (billingAddress) {
                        binding.tvChangeA.isVisible = true
                        binding.tvAddAddress.isVisible = false
                        binding.layoutAddress1.isVisible = true
                        billing_address = address._id ?: ""
                        val completeAddress =
                            "${address.address},${address.locality}, ${address.city},${address.state}"
                        binding.tvName1.text = address.name ?: ""
                        binding.tvMobile1.text = address.mobile_number ?: ""
                        binding.tvCompleteAddress1.text = completeAddress
                    } else {
                        binding.tvChangeA.isVisible = false
                        binding.tvAddAddress.isVisible = true
                    }
                } else {
                    binding.tvAddAddress2.isVisible = true
                    binding.tvChangeAddress.isVisible = false
                }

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
                binding.tvAddAddress2.isVisible = true
                binding.tvChangeAddress.isVisible = false
                binding.layoutAddress.isVisible = false
                binding.layoutAddress1.isVisible = false
            }

            it.response?.paymentDetails?.let {
                setPaymentData(it)
            }

        }

        viewModel.applyPromocodeRes.observe(this) {
            var total = 0.0
            if (binding.totalFinally.text.toString().contains("$"))
                total = binding.totalFinally.text.toString().split("$")[1].toDouble()
            else {
                total = binding.totalFinally.text.toString().toDouble()
            }
            it.response?.let {
                binding.edtPromocode.setText("", TextView.BufferType.EDITABLE)
                discountAmount = calculatePercentage(it.discount ?: 0, total.toDouble())
                total -= discountAmount
                binding.btnApply.text = getString(R.string.remove)
                binding.tvCouponDiscount.text = "-$$discountAmount"
                binding.totalFinally.text = "$" + total.toString()
                promocode_id = it._id ?: ""
            }

        }

    }

    private fun setPaymentData(it: PaymentDetails) {
        binding.totalMrp.text = "$${it.totalMrp}"
        binding.tvDiscount.text = "-$${it.discountOnMrp}"
        binding.tvCouponDiscount.text = "-$${it.couponDiscount}"
        binding.totalFinally.text = "$${it.totalAmount}"
        binding.tvSellingPrice.text = "$" + it.totalAmount.toString()
        binding.tvTax.text = "$0"
    }

    private fun getModify2(cartData: List<CartData>): ArrayList<String> {
        val category = ArrayList<String>()
        cartData.forEach {
            category.add(it.product_id?.sub_category ?: "")
        }
        return category
    }

    private fun getModify1(cartData: List<CartData>): ArrayList<String> {
        val category = ArrayList<String>()
        cartData.forEach {
            category.add(it.product_id?.category ?: "")
        }
        return category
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
                }
            }
    }

    override fun onDeleteClick(position: Int, cartId: String) {
        if (redirected_from == Enums.buy_now.toString()) {
            val params = HashMap<Any?, Any?>()
            params[Enums.product_id.toString()] = product_id
            params[Enums.varient_id.toString()] = variant_id
            params[Enums.quantity.toString()] = 0
            params[Enums.size.toString()] = size
            /*   params[Enums.device_token.toString()] = sharedPreference.deviceToken*/
            viewModel.getBuyNow(sharedPreference.accessToken, params)
            binding.emptyBag.mainLayout.visibility = View.VISIBLE
            binding.itemLayout.visibility = View.GONE
        } else {
            val params = HashMap<Any?, Any?>()
            params[Enums._id.toString()] = cartId
            params[Enums.device_token.toString()] = sharedPreference.deviceToken
            viewModel.deleteCartItem(sharedPreference.accessToken, params)
            cartAdapter.deleteItem(position)
            if (cartAdapter.getCartSize() == 0) {
                binding.emptyBag.mainLayout.visibility = View.VISIBLE
                binding.itemLayout.visibility = View.GONE
            }
        }
    }

    override fun minusPlusClick(position: Int, quantity: Int, type: String, cartId: String) {
        cartAdapter.updateCount(position, quantity)
        var total = binding.totalFinally.text.toString().replace("$", "").toDouble()
        total += discountAmount
        binding.btnApply.text = getString(R.string.apply)
        binding.edtPromocode.setText("", TextView.BufferType.EDITABLE)
        binding.tvCouponDiscount.text = "0"
        promocode_id = ""
        binding.totalFinally.text = "$" + total.toString()
        if (type == Enums.plus.toString()) {
            if (redirected_from == Enums.buy_now.toString()) {
                val params = HashMap<Any?, Any?>()
                params[Enums.product_id.toString()] = product_id
                params[Enums.varient_id.toString()] = variant_id
                params[Enums.quantity.toString()] = quantity
                params[Enums.size.toString()] = size
                /*   params[Enums.device_token.toString()] = sharedPreference.deviceToken*/
                viewModel.getBuyNow(sharedPreference.accessToken, params)
            } else {
                val params = HashMap<Any?, Any?>()
                params[Enums.cart_id.toString()] = cartId
                params[Enums.device_token.toString()] = sharedPreference.deviceToken
                viewModel.incrementCartItem(sharedPreference.accessToken, params)
            }

        } else {
            if (redirected_from == Enums.buy_now.toString()) {
                val params = HashMap<Any?, Any?>()
                params[Enums.product_id.toString()] = product_id
                params[Enums.varient_id.toString()] = variant_id
                params[Enums.quantity.toString()] = quantity
                params[Enums.size.toString()] = size
                /*   params[Enums.device_token.toString()] = sharedPreference.deviceToken*/
                viewModel.getBuyNow(sharedPreference.accessToken, params)
            } else {
                if (quantity < 1) {
                    val params = HashMap<Any?, Any?>()
                    params[Enums._id.toString()] = cartId
                    params[Enums.device_token.toString()] = sharedPreference.deviceToken
                    viewModel.deleteCartItem(sharedPreference.accessToken, params)
                    cartAdapter.deleteItem(position)
                    if (cartAdapter.getCartSize() == 0) {
                        binding.emptyBag.mainLayout.visibility = View.VISIBLE
                        binding.itemLayout.visibility = View.GONE
                    }
                } else {
                    val params = HashMap<Any?, Any?>()
                    params[Enums.cart_id.toString()] = cartId
                    params[Enums.device_token.toString()] = sharedPreference.deviceToken
                    viewModel.decrementCartItem(sharedPreference.accessToken, params)
                }
            }
        }
    }

    override fun onSubmit(from: String, to: String, message: String) {
        binding.wishLayout.visibility = View.VISIBLE
        binding.tvAddWish.isVisible = false
        binding.tvFrom.text = from
        binding.tvTo.text = to
        binding.tvMessage.text = message
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (resultCode == RESULT_OK && requestCode == REQUEST_CODE) {
            val str = data?.getStringExtra(Enums.address.toString())
            val addressData: AddressData? = Gson().fromJson(str, AddressData::class.java)
            delivery_address = addressData?._id ?: ""
            binding.layoutAddress1.isVisible = true
            binding.layoutAddress.isVisible = true
            val checkedDrawable =
                ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_true)
            val uncheckedDrawable =
                ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_false)

            if (billing_address == delivery_address) {
                binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    checkedDrawable,
                    null,
                    null,
                    null
                )
                billingAddress = true
                binding.tvAddAddress.visibility = View.GONE

            } else {
                binding.tvAddAddress.visibility = View.VISIBLE
                binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    uncheckedDrawable,
                    null,
                    null,
                    null
                )
                billingAddress = false

            }

            addAddressClick = true
            addressData?.let {
                billing_address = it._id ?: ""
                val completeAddress =
                    "${it.address},${it.locality}, ${it.city},${it.state}"
                binding.tvName1.text = it.name ?: ""
                binding.tvMobile1.text = it.mobile_number ?: ""
                binding.tvCompleteAddress1.text = completeAddress
            }
        }

        if (resultCode == RESULT_OK && requestCode == 131) {
            val str = data?.getStringExtra(Enums.address.toString())
            val addressData: AddressData? = Gson().fromJson(str, AddressData::class.java)
            billing_address = addressData?._id ?: ""
            binding.layoutAddress1.isVisible = true
            binding.layoutAddress.isVisible = true
            billingAddress = false
            val uncheckedDrawable =
                ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_false)
            binding.tvAddAddress.visibility = View.VISIBLE
            binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                uncheckedDrawable,
                null,
                null,
                null
            )
            billingAddress = false



            addAddressClick = true
            addressData?.let {
                billing_address = it._id ?: ""
                val completeAddress =
                    "${it.address},${it.locality}, ${it.city},${it.state}"
                binding.tvName1.text = it.name ?: ""
                binding.tvMobile1.text = it.mobile_number ?: ""
                binding.tvCompleteAddress1.text = completeAddress
            }
        }

        if (resultCode == RESULT_OK && requestCode == 121) {
            val str = data?.getStringExtra(Enums.address.toString())
            val addressData: AddressData? = Gson().fromJson(str, AddressData::class.java)
            delivery_address = addressData?._id ?: ""
            binding.layoutAddress1.isVisible = true



            addAddressClick = true
            addressData?.let {
                billing_address = it._id ?: ""
                val completeAddress =
                    "${it.address},${it.locality}, ${it.city},${it.state}"
                binding.tvName.text = it.name ?: ""
                binding.tvMobile.text = it.mobile_number ?: ""
                binding.tvCompleteAddress.text = completeAddress
            }
        }


        if (requestCode == 111) {

            val uncheckedDrawable =
                ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_false)
            binding.tvAddAddress.visibility = View.VISIBLE
            binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                uncheckedDrawable,
                null,
                null,
                null
            )
            billingAddress = false
            val str = data?.getStringExtra(Enums.address.toString())
            val addressData: AddressData? = Gson().fromJson(str, AddressData::class.java)
            billing_address = addressData?._id ?: ""
            binding.layoutAddress1.isVisible = true
            addressData?.let {
                billing_address = it._id ?: ""
                val completeAddress =
                    "${it.address},${it.locality}, ${it.city},${it.state}"
                binding.tvName1.text = it.name ?: ""
                binding.tvMobile1.text = it.mobile_number ?: ""
                binding.tvCompleteAddress1.text = completeAddress
            }
            if (billing_address == delivery_address) {
                val checkedDrawable =
                    ContextCompat.getDrawable(requireContext(), R.drawable.ic_checked_true)
                binding.tvAddAddress.visibility = View.VISIBLE
                binding.tvBillingAddress.setCompoundDrawablesRelativeWithIntrinsicBounds(
                    checkedDrawable,
                    null,
                    null,
                    null
                )
                billingAddress = true
            }

        }
    }

    override fun onApply1(discount: Int, code: String, id: String) {
        var total = 0.0
        if (binding.totalFinally.text.toString().contains("$"))
            total = binding.totalFinally.text.toString().split("$")[1].toDouble()
        else {
            total = binding.totalFinally.text.toString().toDouble()
        }
        discountAmount = calculatePercentage(discount, total.toDouble())
        total -= discountAmount
        binding.edtPromocode.setText(code, TextView.BufferType.EDITABLE)
        binding.btnApply.text = getString(R.string.remove)
        binding.tvCouponDiscount.text = "-$$discountAmount"
        binding.totalFinally.text = "$" + total.toString()
        promocode_id = id
    }

    fun calculatePercentage(original: Int, per: Double): Double {
        val originalValue = original
        val percentage = per
        val result = (percentage / 100.0) * originalValue
        val formattedResult = String.format("%.1f", result)
        return formattedResult.toDouble()
        Toast.makeText(requireContext(), result.toString(), Toast.LENGTH_SHORT).show()
    }
}