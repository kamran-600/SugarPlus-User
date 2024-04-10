package com.sugerplus.ui.home

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import co.tamara.sdk.PaymentResult
import co.tamara.sdk.TamaraPayment
import co.tamara.sdk.TamaraPaymentHelper
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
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
import com.sugerplus.adapter.HomeCategoryAdapter
import com.sugerplus.adapter.LatestItemAdapter
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.ViewPagerBannerAdapter
import com.sugerplus.adapter.clickBanner
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentHomeBinding
import com.sugerplus.request.RequestPayment
import com.sugerplus.response.BannerData
import com.sugerplus.response.ProductDetails
import com.sugerplus.ui.Notification.NotificationActivity
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.ui.product.ProductDetailsActivity
import com.sugerplus.ui.product.ProductListActivity
import com.sugerplus.ui.product.SearchProductActivity
import com.sugerplus.util.AppConstant
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Const.showToast
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.showToast
import com.sugerplus.viewmodel.M2ViewModel
import com.sugerplus.viewmodel.M7ViewModel

class HomeFragment : BaseFragment<FragmentHomeBinding>(),
    RecommendationsItemAdapter.ProductItemClickListener {
    lateinit var m2ViewModel: M2ViewModel
    private lateinit var viewModel: M7ViewModel
    private var mBannerList = ArrayList<BannerData>()
    private lateinit var adapter: ViewPagerBannerAdapter
    private var numPages = 0
    var handler: Handler? = Handler(Looper.getMainLooper())
    private var currentPageBannerTop = 0
    val DELAY_MS: Long = 2000
    val TAG = HomeFragment::class.java.simpleName
    val list = ArrayList<ProductDetails>()
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(
            Enums.recommendation.toString(),
            requireContext().getString(R.string.login_first)
        )
    }

    override fun getViewBinding(container: ViewGroup?): FragmentHomeBinding {
        return FragmentHomeBinding.inflate(layoutInflater, container, false)
    }

    @SuppressLint("SetJavaScriptEnabled")
    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        val tokenTest =
            MFSDK.init(AppConstant.tokenTest, MFCountry.SAUDI_ARABIA, MFEnvironment.TEST)
        MFSDK.setUpActionBar("MyFatoorah Payment", R.color.white, R.color.white, true)
        CommonUtils.changeStatusBar(requireActivity())



        LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
        FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
            if (task.isSuccessful) {
                val token = task.result
                Log.e(TAG, "DEVICE_TOKEN ==>> $token ")
                SharedPreferenceUtil.getInstance(requireContext()).deviceToken = token
            }
        })
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
    }
    override fun onResume() {
        super.onResume()
        m2ViewModel.homePage(sharedPreference.accessToken, language = sharedPreference.language)
        binding.rvCourseFeatured.adapter =
            RecommendationsItemAdapter(requireContext(), list, Enums.product.toString())
        viewModel.notificationList(
            access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
            language = SharedPreferenceUtil.getInstance(requireContext()).language
        )
    }

    override fun initControl() {
        binding.imglocation.setOnClickListener {
            myFatoorahPaymentGateway()
        }
        binding.searchBox.setOnClickListener {
            startActivity(Intent(requireContext(), SearchProductActivity::class.java))
            /*  if (sharedPreference.isLogin)
                 startActivity(Intent(requireContext(),SearchProductActivity::class.java))
                 else requireContext().showToastMessage("Please login first")*/
        }
        binding.tvView2.setOnClickListener {
            startActivity(
                Intent(requireContext(), ProductListActivity::class.java)
                    .putExtra(Enums.category.toString(), "")
                    .putExtra(Enums.redirected_from.toString(), Enums.recommendation.toString()))
        }
        binding.language.setOnClickListener {
            if (binding.includedLanguage.mainLayout11.isVisible) {
                binding.includedLanguage.mainLayout11.visibility = View.GONE
            } else {
                binding.includedLanguage.mainLayout11.visibility = View.VISIBLE
            }
        }
        binding.includedLanguage.layoutArbic.setOnClickListener {
           // m2ViewModel.changeLanguage(access_token = sharedPreference.accessToken,language = "ar")

            sharedPreference.language = "ar"
            startActivity(Intent(requireContext(), HomeActivity::class.java))
            (activity as HomeActivity).finish()
            LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
            m2ViewModel.homePage(sharedPreference.accessToken, language = sharedPreference.language)
            binding.language.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.language_flag_arabic
                )
            )
            binding.includedLanguage.mainLayout11.visibility = View.GONE
        }
        binding.includedLanguage.layoutEnglish.setOnClickListener {
          //  m2ViewModel.changeLanguage(access_token = sharedPreference.accessToken,language = "en")



            sharedPreference.language = "en"
            startActivity(Intent(requireContext(), HomeActivity::class.java))
            (activity as HomeActivity).finish()
            LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
            m2ViewModel.homePage(sharedPreference.accessToken, language = sharedPreference.language)
            binding.language.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.language_flag_english
                )
            )
            binding.includedLanguage.mainLayout11.visibility = View.GONE
        }
        binding.tvCatViewall.setOnClickListener {
            (activity as HomeActivity).movetoCat("")
        }
        binding.imageView14.setOnClickListener {
            if (sharedPreference.isLogin) {
                startActivity(Intent(requireContext(), NotificationActivity::class.java))
            } else {
                messageDialog.show(requireActivity().supportFragmentManager, TAG)
            }
        }
    }

    override fun observer() {
        m2ViewModel.changeLanguageResponse.observe(this){
         //   sharedPreference.language = it.response?.language.toString()
            showToast(requireContext(),it.message.toString())
        }
        viewModel.responseNotificationList.observe(this) {
            if (it.response?.is_unread_count != 0) {
                binding.tvCount.visibility = View.VISIBLE
                binding.tvCount.text = (it.response?.is_unread_count ?: "").toString()
            }
        }
        m2ViewModel.error.observe(requireActivity()) {
            ErrorUtil.handlerGeneralError(requireContext(), it)
        }
        m2ViewModel.addFavoritesRes.observe(viewLifecycleOwner) {
            Toast.makeText(requireContext(), it.message, Toast.LENGTH_SHORT).show()
        }
        m2ViewModel.progress.observe(requireActivity()) {
            if (it) binding.progressBar11.visibility =
                View.VISIBLE else binding.progressBar11.visibility = View.INVISIBLE
        }

        m2ViewModel.homePageRes.observe(this) {
            it.response?.banner_list?.let {
                mBannerList.addAll(it)
                viewPagerPlusIndicator(it)
            }
            it.response?.latest_product_list?.let {
                binding.rvCourse.adapter = LatestItemAdapter(
                    requireContext(),
                    it,
                    object : LatestItemAdapter.onSelect {
                        override fun onClick(id: String) {
                            /*  (activity as HomeActivity).catId = id
                              (activity as HomeActivity).moveToCat()*/
                            startActivity(
                                Intent(requireContext(), ProductDetailsActivity::class.java)
                                    .putExtra(Enums.id.toString(), id)
                            )
                        }
                    })
            }
            it.response?.category_list?.let {
                binding.rvCategory.adapter = HomeCategoryAdapter(
                    requireContext(),
                    it,
                    object : HomeCategoryAdapter.onSelectCate {
                        override fun onClick(id: String, position: Int) {
                            if (position != 0) {
                                (activity as HomeActivity).movetoCat(id, position)
                            } else
                                (activity as HomeActivity).movetoCat(id, 0)
                        }
                    })
            }

            it.response?.recommendations?.let {
                val adapter =
                    RecommendationsItemAdapter(requireContext(), it, Enums.product.toString())
                adapter.setListener(this)
                binding.rvCourseFeatured.adapter = adapter
                adapter.notifyDataSetChanged()

            }
        }


        m2ViewModel.notifyRes.observe(this) {
            //  requireContext().showToastMessage(it.message ?: "")
        }


    }


    override fun onPause() {
        super.onPause()
        handler?.removeCallbacks(runnable)
    }


    private fun viewPagerPlusIndicator(bannerList: ArrayList<BannerData>) {
        if (mBannerList.isEmpty()) {
            binding.dotsIndicator.visibility = View.GONE
            return
        } else {
            adapter = ViewPagerBannerAdapter(requireContext(), bannerList, object : clickBanner {
                override fun bannner(categoryId: String) {
                    (activity as HomeActivity).movetoCat(categoryId)
                }

            })
            binding.bannerImage.adapter = adapter
        }

        binding.dotsIndicator.setViewPager2(binding.bannerImage)
        numPages = adapter.itemCount
        val dots = arrayOfNulls<ImageView>(numPages)
        for (i in 0 until numPages) {
            dots[i] = ImageView(requireContext())
            val params = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT
            )
            params.setMargins(8, 0, 8, 0)
        }


        binding.bannerImage.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {
            override fun onPageScrolled(
                position: Int, positionOffset: Float, positionOffsetPixels: Int
            ) {
            }

            override fun onPageSelected(position: Int) {
                for (i in 0 until numPages) {
                    if (handler != null) {
                        handler?.removeCallbacks(runnable)
                        handler?.removeCallbacksAndMessages(null)
                        currentPageBannerTop = position
                        handler?.postDelayed(runnable, DELAY_MS)
                    }

                }
            }
        })
    }


    internal var runnable: Runnable = object : Runnable {
        override fun run() {
            if (binding.bannerImage.currentItem < mBannerList.size - 1) {
                currentPageBannerTop++
                binding.bannerImage.currentItem = currentPageBannerTop
            } else {
                currentPageBannerTop = 0
                binding.bannerImage.currentItem = currentPageBannerTop
            }
            handler?.postDelayed(this, DELAY_MS)

        }
    }

    override fun onProductItemClick(id: String) {
        startActivity(
            Intent(requireContext(), ProductDetailsActivity::class.java)
                .putExtra(Enums.id.toString(), id)
        )
    }

    override fun onFavoriteClick(id: String, position: Int) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        m2ViewModel.addRemoveFavorite(
            sharedPreference.accessToken,
            sharedPreference.language,
            params
        )
    }

    override fun onNotifyProduct(id: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = id
        params[Enums.email.toString()] = sharedPreference.email_id
        params[Enums.device_token.toString()] = sharedPreference.deviceToken
        m2ViewModel.notifyProduct(sharedPreference.accessToken, sharedPreference.language, params)
    }

    override fun showMessage() {
        CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
        messageDialog.show(requireActivity().supportFragmentManager, TAG)
    }
    private fun myFatoorahPaymentGateway() {
        val request1 =
            MFInitiatePaymentRequest(250.0, MFCurrencyISO.SAUDI_ARABIA_SAR)
        MFSDK.initiatePayment(
            request1,
            MFAPILanguage.EN
        ) { result: MFResult<MFInitiatePaymentResponse> ->
            when (result) {
                is MFResult.Success -> {
                    /*....................................GoneProgressBar..........................................*/
                   // binding.progressBar1233.visibility = View.GONE
                    Log.d(ErrorUtil.TAG, "Response: " + Gson().toJson(result.response))
                }
                is MFResult.Fail ->
                    Log.d(ErrorUtil.TAG, "Fail: " + Gson().toJson(result.error))

                else -> {
                }
            }
        }
            val request: MFExecutePaymentRequest =
                MFExecutePaymentRequest(2, 250.0)
            request.userDefinedField = "CK-123455"
            MFSDK.executePayment(
                requireActivity(),
                request,
                MFAPILanguage.EN,
                onInvoiceCreated = { Log.d(ErrorUtil.TAG, "invoiceId: $it") }
            ) { _: String, result: MFResult<MFGetPaymentStatusResponse> ->
                when (result) {
                    is MFResult.Success -> {
                        /*...............Sucess Api.........Api hit eventPayment..................................*/


                        /*............................DialogPayment Sucess.................................*/
                        Log.d(ErrorUtil.TAG, "Response: " + Gson().toJson(result.response))
                    }
                    is MFResult.Fail -> {

                        Log.d(ErrorUtil.TAG, "Fail: " + Gson().toJson(result.error))
                    }
                    else -> {}
                }

        } }



}