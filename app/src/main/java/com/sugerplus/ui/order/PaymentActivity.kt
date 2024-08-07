package com.sugerplus.ui.order

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.content.Intent
import android.graphics.Bitmap
import android.os.Build
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.webkit.WebResourceRequest
import android.webkit.WebResourceResponse
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Button
import android.widget.RadioButton
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import co.tamara.sdk.PaymentResult
import co.tamara.sdk.TamaraPayment
import co.tamara.sdk.TamaraPaymentHelper
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.gson.Gson
import com.myfatoorah.sdk.entity.executepayment.MFExecutePaymentRequest
import com.myfatoorah.sdk.entity.initiatepayment.MFInitiatePaymentRequest
import com.myfatoorah.sdk.entity.initiatepayment.MFInitiatePaymentResponse
import com.myfatoorah.sdk.entity.paymentstatus.MFGetPaymentStatusResponse
import com.myfatoorah.sdk.enums.MFAPILanguage
import com.myfatoorah.sdk.enums.MFCountry
import com.myfatoorah.sdk.enums.MFCurrencyISO
import com.myfatoorah.sdk.enums.MFEnvironment
import com.myfatoorah.sdk.views.MFResult
import com.myfatoorah.sdk.views.MFSDK
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityPaymentBinding
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.request.RequestPayment
import com.sugerplus.request.tamaraPaymentGatewayRequest
import com.sugerplus.response.ResponsePayment
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.AppConstant
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.ErrorUtil.TAG
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.showToast
import com.sugerplus.viewmodel.M2ViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale


class PaymentActivity : BaseActivity<ActivityPaymentBinding>() {
    lateinit var viewModel: M2ViewModel
    var finalPrice: Float? = 0f
    var radioPosition: Int? = 0
    var checkoutUrl: String? = ""
    var successUrl: String? = ""
    var tamaraOrderID: String? = ""
    var tamaraDate: String? = ""
    var tamarAmount: String? = ""
    override fun getViewBinding(): ActivityPaymentBinding {
        return ActivityPaymentBinding.inflate(layoutInflater)
    }

    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(this, sharedPreference.language)
    }

    @SuppressLint("SetJavaScriptEnabled")
    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        if (sharedPreference.language == "ar") {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )

        }

        MFSDK.init(AppConstant.tokenTest, MFCountry.SAUDI_ARABIA, MFEnvironment.LIVE)
        MFSDK.setUpActionBar("MyFatoorah Payment", R.color.white, R.color.white, true)
        CommonUtils.changeStatusBar(this@PaymentActivity)
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        binding.included55.btnAction.text = getString(R.string.pay_now)
        binding.rgPayment.setOnCheckedChangeListener { group, checkedId ->
            val radioButton = findViewById<RadioButton>(checkedId)
            radioPosition = group.indexOfChild(radioButton)
            println("Position of the checked RadioButton: $radioPosition")
        }
        binding.included55.btnAction.setOnClickListener {
            if (binding.rgPayment.checkedRadioButtonId === -1) {
                showToast("Please select payment options")
            } else if (radioPosition == 2) {
                binding.mWebView.visibility = View.VISIBLE
                binding.ccTesting.visibility = View.GONE
                binding.mWebView.settings.javaScriptEnabled = true
                binding.mWebView.settings.domStorageEnabled = true
                binding.mWebView.loadUrl(checkoutUrl ?: "")
                openWebView()
            } else {
                binding.progressBar1233.visibility = View.VISIBLE
                myFatoorahPaymentGateway()
                val redirected_from = intent.getStringExtra(Enums.redirected_from.toString())
                val data = intent.getStringExtra(Enums.place_order.toString()).toString()
                val place = Gson().fromJson(data, PlaceOrderModel::class.java)
                val params = HashMap<Any?, Any?>()
                /* params[Enums.category.toString()] = arrayListOf<String>("6553af52f398e936da22594a")
                 params[Enums.sub_category.toString()] = arrayListOf<String>("655605e534960ec38ae00f5d")*/
                val orderType: Int = if (redirected_from == Enums.buy_now.toString()) {
                    OrderTYpe.BUY_NOW.type
                } else {
                    OrderTYpe.CART.type
                }
                /*                val req =
                                    RequestPayment(
                                        "card",
                                        "1",
                                        intent.getStringExtra("orderid").toString(),
                                        "dfghjk",
                                        orderType.toString()
                                    )
                                viewModel.confirmOrder(SharedPreferenceUtil.getInstance(this).accessToken, req)*/

            }
        }
        val data = intent.getStringExtra(Enums.place_order.toString()).toString()
        if (data.isNotEmpty() && data != "null") {
            val place = Gson().fromJson(data, PlaceOrderModel::class.java)
            tamaraOrderID = place.product_id.toString()
            binding.totalMrp.text="${resources.getString(R.string.sarr)+" "}${place.total_mrp.toFloat()}"
            binding.totalFinally.text = "${resources.getString(R.string.sarr)+" "}${place.total_amount.toFloat()}"
            binding.tvShippingAmt.text = "+${resources.getString(R.string.sarr)+" "}${place.shipping_price.toFloat()}"
           // binding.totalMrp.text = "SAR ${place.total_mrp.toFloat()}"
           // binding.totalFinally.text = "SAR ${place.total_amount.toFloat()}"
          //  binding.tvTax.text = "+SAR " + place.tax
           // binding.tvShippingAmt.text = "+SAR " + place.shipping_price.toFloat()
            finalPrice = place.total_amount.toFloat()
            binding.tvShippingCom.text = place.shipping_company_data?.vendor_name
        }
    }

    override fun initControl() {
        TamaraPayment.initialize(
            AppConstant.AUTH_TOKEN,
            AppConstant.API_URL,
            AppConstant.NOTIFICATION_WEB_HOOK_URL,
            AppConstant.PUBLISH_KEY,
            AppConstant.NOTIFICATION_TOKEN,
            true
        )
        binding.tvBack.setOnClickListener { showCancelDialog() }
        intent.getStringExtra("")
        viewModel.tamaraPaymentgateway(
            access_token = sharedPreference.accessToken,
            language = sharedPreference.language,
            request = tamaraPaymentGatewayRequest(
                order_id = intent.getStringExtra("orderid").toString()
            )
        )
    }
    override fun observer() {
        viewModel.tamaraPaymentResponse.observe(this) {
            showDialogTamara()
        }
        viewModel.tamaraPaymentgatewayResponse.observe(this) {
            checkoutUrl = it.response?.checkout_url
        }
        viewModel.confirmOrderRes.observe(this) {
            it.response?.let { it1 -> showDialog(it1) }
        }
        viewModel.progress.observe(this) {
            binding.progressBar1233.isVisible = it
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }
        viewModel.cancelOrderRes.observe(this) {
            finish()
        }
    }

    private fun showDialog(data: ResponsePayment.Response) {
        val dialog = AlertDialog.Builder(this).create()
        val v = LayoutInflater.from(this).inflate(R.layout.payment_success, null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.apply {
            dialog.setView(v)
            setCancelable(false)
            val order = v.findViewById<TextView>(R.id.tvOrderId)
            val date = v.findViewById<TextView>(R.id.tvdeliveryDate)
            val tvamount = v.findViewById<TextView>(R.id.tvAmount)
            val btn = v.findViewById<TextView>(R.id.aa)
            order.text = "# ${data.order_id}"
            tamaraDate = date.toString()
            tamarAmount = tvamount.toString()
            getdata(order, tvamount, date)
            btn.setOnClickListener {
                dialog.dismiss()
                startActivity(Intent(this@PaymentActivity, HomeActivity::class.java))
                finishAffinity()
            }
        }.show()
    }

    private fun getdata(order: TextView, tvamount: TextView, date: TextView) {
        tvamount.text="${resources.getString(R.string.sarr)+" "}${intent.getStringExtra("amount")}"
        //tvamount.text = "SAR ${intent.getStringExtra("amount")}"
        date.text =
            convertTimestampToFormattedDate(intent.getStringExtra("date").toString().toLong())
    }

    private fun convertTimestampToFormattedDate(timestamp: Long): String {
        val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val date = Date(timestamp)
        return dateFormat.format(date)
    }

    enum class OrderTYpe(val type: Int) {
        CART(0),
        BUY_NOW(1),
    }

    private fun showCancelDialog() {
        val dialog = AlertDialog.Builder(this).create()
        val v = LayoutInflater.from(this).inflate(R.layout.dialog_cancel_payment, null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.apply {
            dialog.setView(v)
            setCancelable(false)
            val btnNo = v.findViewById<Button>(R.id.button3)
            val btnYes = v.findViewById<Button>(R.id.button2)
            btnNo.setOnClickListener {
                dialog.dismiss()
            }
            btnYes.setOnClickListener {
                onBackPressedDispatcher.onBackPressed()
                /* val params = HashMap<Any?, Any?>()
                params[Enums.order_id.toString()] = intent.getStringExtra("orderid").toString()
                params[Enums.cancle_reason.toString()] = "Cancel Payment"
                viewModel.cancelOrder(
                    sharedPreference.accessToken,
                   *//* sharedPreference.language,*//*
                    params
                )*/
                dialog.dismiss()
            }
        }.show()
    }

    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        showCancelDialog()
    }

    /*..........MyFatoorah..Payment..GateWay .....................................*/
    @SuppressLint("SuspiciousIndentation")
    private fun myFatoorahPaymentGateway() {
        val request1 =
            MFInitiatePaymentRequest(finalPrice?.toDouble(), MFCurrencyISO.SAUDI_ARABIA_SAR)
        MFSDK.initiatePayment(
            request1,
            MFAPILanguage.EN
        ) { result: MFResult<MFInitiatePaymentResponse> ->
            when (result) {
                is MFResult.Success -> {
                    /*....................................GoneProgressBar..........................................*/
                    binding.progressBar1233.visibility = View.GONE
                    Log.d(TAG, "Response: " + Gson().toJson(result.response))
                }

                is MFResult.Fail ->
                    Log.d(TAG, "Fail: " + Gson().toJson(result.error))

                else -> {
                }
            }
        }
        when (radioPosition) {
            0 -> {
                val request: MFExecutePaymentRequest =
                    MFExecutePaymentRequest(2, finalPrice?.toDouble())
                request.userDefinedField = "CK-123455"
                MFSDK.executePayment(
                    this,
                    request,
                    MFAPILanguage.EN,
                    onInvoiceCreated = { Log.d(TAG, "invoiceId: $it") }
                ) { _: String, result: MFResult<MFGetPaymentStatusResponse> ->
                    when (result) {
                        is MFResult.Success -> {
                            /*...............Sucess Api.........Api hit eventPayment..................................*/
                            val req =
                                RequestPayment(
                                    result.response.invoiceTransactions?.get(0)?.paymentGateway?:"card",
                                    "1",
                                    intent.getStringExtra("orderid").toString(),
                                    result.response.invoiceTransactions?.get(0)?.transactionId.toString(),
                                    order_type = "1",
                                    0,
                                    payment_gateway_response_my_fatoorah = result.response,
                                    payment_gateway_response_tamara = null
                                )
                            viewModel.confirmOrder(
                                SharedPreferenceUtil.getInstance(this).accessToken,
                                sharedPreference.language,
                                req
                            )
                            /*............................DialogPayment Sucess.................................*/
                            Log.d(TAG, "Response: " + Gson().toJson(result.response))
                        }

                        is MFResult.Fail -> {
                            showToast(result.error.message.toString())
                            Log.d(TAG, "Fail: " + Gson().toJson(result.error))
                        }

                        else -> {}
                    }
                }
            }

            4 -> {
                val request: MFExecutePaymentRequest =
                    MFExecutePaymentRequest(32, finalPrice?.toDouble())
                request.userDefinedField = "CK-123455"
                MFSDK.executePayment(
                    this,
                    request,
                    MFAPILanguage.EN,
                    onInvoiceCreated = { Log.d(TAG, "invoiceId: $it") }
                ) { _: String, result: MFResult<MFGetPaymentStatusResponse> ->
                    when (result) {
                        is MFResult.Success -> {
                            /*...............Sucess Api.........Api hit eventPayment..................................*/
                            val req =
                                RequestPayment(
                                    result.response.invoiceTransactions?.get(0)?.paymentGateway?:"card",
                                    "1",
                                    intent.getStringExtra("orderid").toString(),
                                    result.response.invoiceTransactions?.get(0)?.transactionId.toString(),
                                    order_type = "1",
                                    0,
                                    payment_gateway_response_my_fatoorah = result.response,
                                    payment_gateway_response_tamara = null
                                )
                            viewModel.confirmOrder(
                                SharedPreferenceUtil.getInstance(this).accessToken,
                                sharedPreference.language,
                                req
                            )
                            /*............................DialogPayment Sucess.................................*/
                            Log.d(TAG, "Response: " + Gson().toJson(result.response))
                        }

                        is MFResult.Fail -> {
                            showToast(result.error.message.toString())
                            Log.d(TAG, "Fail: " + Gson().toJson(result.error))
                        }

                        else -> {}
                    }
                }
            }

            else -> {
                val request: MFExecutePaymentRequest =
                    MFExecutePaymentRequest(2, finalPrice?.toDouble())
                request.userDefinedField = "CK-123455"
                MFSDK.executePayment(
                    this,
                    request,
                    MFAPILanguage.EN,
                    onInvoiceCreated = { Log.d(TAG, "invoiceId: $it") }
                ) { invoiceId: String, result: MFResult<MFGetPaymentStatusResponse> ->
                    when (result) {
                        is MFResult.Success -> {
                            result.response.invoiceTransactions?.get(0)?.paymentGateway
                            Log.d(TAG, "Response: " + Gson().toJson(result.response))
                            /*...............Sucess Api.........Api hit eventPayment..................................*/
                            val req =
                                RequestPayment(
                                    result.response.invoiceTransactions?.get(0)?.paymentGateway?:"card",
                                    "1",
                                    intent.getStringExtra("orderid").toString(),
                                    result.response.invoiceTransactions?.get(0)?.transactionId.toString(),
                                    order_type = "1",
                                    0,
                                    payment_gateway_response_my_fatoorah = result.response,
                                    payment_gateway_response_tamara = null,

                                    )
                            viewModel.confirmOrder(
                                SharedPreferenceUtil.getInstance(this).accessToken,
                                sharedPreference.language,
                                req
                            )
                            /*............................DialogPayment Sucess.................................*/
                            Log.d(TAG, "Response: " + Gson().toJson(result.response))
                        }

                        is MFResult.Fail -> {
                            showToast(result.error.message.toString())
                            Log.d(TAG, "Fail: " + Gson().toJson(result.error))
                        }

                        else -> {}
                    }
                }
            }
        }
    }

    /*...........Tamara PaymentGateWay STATUS_SUCCESS And STATUS_FAILURE,.STATUS_CANCEL.............................*/
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (TamaraPaymentHelper.shouldHandleActivityResult(requestCode, resultCode, data)) {
            val result = TamaraPaymentHelper.getData(data!!)
            when (result?.status) {
                PaymentResult.STATUS_CANCEL -> {
                    Toast.makeText(this, "Payment cancelled!", Toast.LENGTH_LONG).show()
                }

                PaymentResult.STATUS_FAILURE -> {
                    Toast.makeText(
                        this,
                        result.getMessage() ?: "Something went wrong",
                        Toast.LENGTH_LONG
                    ).show()
                }

                PaymentResult.STATUS_SUCCESS -> {

                    val checkoutSession = TamaraPaymentHelper.checkOutSession(data)
                    Log.d("TAG", "checkoutSession>>>>>: ${checkoutSession?.order_id}")
                    Toast.makeText(this, "Payment success!", Toast.LENGTH_LONG).show()
                    /*...............Sucess Api.........Api hit eventPayment..................................*/
                    showToast("hello complete dialog")
                }
            }
        }
    }

    private fun openWebView() {
        binding.mWebView.webViewClient = object : WebViewClient() {
            override fun onPageStarted(view: WebView?, url: String?, favicon: Bitmap?) {
                successUrl = url
                val srt = successUrl.toString()
                if (url!!.contains("https://sugar-plus.co/admin_panel/tamara-payment/success")) {
                    viewModel.tamaraPaymentSucessApi(
                        access_token = sharedPreference.accessToken,
                        order_id = intent.getStringExtra("orderid").toString()
                    )

                } else if (url!!.contains("https://sugar-plus.co/admin_panel/tamara-payment/cancel")) {
                    showToast("payment cancel")
                    finish()

                } else if (url!!.contains("https://sugar-plus.co/admin_panel/tamara-payment/failure")) {
                    showToast("payment failure")
                    finish()
                }
            }

            override fun shouldOverrideUrlLoading(view: WebView?, url: String): Boolean {
                return false
            }

            override fun onPageFinished(view: WebView?, url: String?) {
            }

            override fun shouldInterceptRequest(
                view: WebView?,
                request: WebResourceRequest?
            ): WebResourceResponse? {
                return super.shouldInterceptRequest(view, request)
                return super.shouldInterceptRequest(view, request)
            }
        }
    }

    private fun showDialogTamara() {
        val dialog = AlertDialog.Builder(this).create()
        val v = LayoutInflater.from(this).inflate(R.layout.payment_success, null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
        dialog.apply {
            dialog.setView(v)
            setCancelable(false)
            val order = v.findViewById<TextView>(R.id.tvOrderId)
            val date = v.findViewById<TextView>(R.id.tvdeliveryDate)
            val tvamount = v.findViewById<TextView>(R.id.tvAmount)
            val btn = v.findViewById<TextView>(R.id.aa)
            order.text = "# ${intent.getStringExtra("paymentOrderID").toString()}"
            tamaraDate = date.toString()
            tamarAmount = tvamount.toString()
            getdata(order, tvamount, date)
            btn.setOnClickListener {
                dialog.dismiss()
                startActivity(Intent(this@PaymentActivity, HomeActivity::class.java))
                finishAffinity()
            }
        }.show()
    }
}


