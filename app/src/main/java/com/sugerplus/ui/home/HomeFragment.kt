package com.sugerplus.ui.home

import android.annotation.SuppressLint
import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.view.WindowManager
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import com.myfatoorah.sdk.enums.MFCountry
import com.myfatoorah.sdk.enums.MFEnvironment
import com.myfatoorah.sdk.views.MFSDK
import com.sugerplus.R
import com.sugerplus.adapter.HomeCategoryAdapter
import com.sugerplus.adapter.LatestItemAdapter
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.ViewPagerBannerAdapter
import com.sugerplus.adapter.clickBanner
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentHomeBinding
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
    val DELAY_MS: Long = 3000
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
            MFSDK.init(AppConstant.tokenTest, MFCountry.SAUDI_ARABIA, MFEnvironment.LIVE)
        MFSDK.setUpActionBar("MyFatoorah Payment", R.color.white, R.color.white, true)
        CommonUtils.changeStatusBar(requireActivity())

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
        LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
        val layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvCourseFeatured.layoutManager = layoutManager
        m2ViewModel.homePage(sharedPreference.accessToken, language = sharedPreference.language)
        binding.rvCourseFeatured.adapter =
            RecommendationsItemAdapter(requireContext(), list, Enums.product.toString())
        viewModel.notificationList(
            access_token = SharedPreferenceUtil.getInstance(requireContext()).accessToken,
            language = SharedPreferenceUtil.getInstance(requireContext()).language
        )
        if (sharedPreference.language == "ar")
        {
            binding.language.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.language_flag_arabic
                )
            )
            binding.tvLang.text = getString(R.string.arr)
        } else {
            binding.language.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.language_flag_english
                )
            )
            binding.tvLang.text = getString(R.string.eng)
        }
    }

    @SuppressLint("SetTextI18n")
    override fun initControl() {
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
                    .putExtra(Enums.redirected_from.toString(), Enums.recommendation.toString())
            )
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
            LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
            m2ViewModel.homePage(sharedPreference.accessToken, language = sharedPreference.language)
            binding.language.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.language_flag_arabic
                )
            )
            binding.tvLang.text = getString(R.string.arr)
            binding.includedLanguage.mainLayout11.visibility = View.GONE
            startActivity(Intent(requireContext(), HomeActivity::class.java))
            (activity as HomeActivity).finish()
        }
        binding.includedLanguage.layoutEnglish.setOnClickListener {
            //  m2ViewModel.changeLanguage(access_token = sharedPreference.accessToken,language = "en")


            sharedPreference.language = "en"
            LocaleHelper.setLocale(requireActivity(), sharedPreference.language)
            m2ViewModel.homePage(sharedPreference.accessToken, language = sharedPreference.language)
            binding.language.setImageDrawable(
                ContextCompat.getDrawable(
                    requireContext(),
                    R.drawable.language_flag_english
                )
            )
            binding.tvLang.text = getString(R.string.eng)
            binding.includedLanguage.mainLayout11.visibility = View.GONE
            startActivity(Intent(requireContext(), HomeActivity::class.java))
            (activity as HomeActivity).finish()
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

    override fun observer() {}

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val activity = activity
        if (activity != null)
        {
            observer2()
        }

    }


    fun observer2() {
        m2ViewModel.changeLanguageResponse.observe(requireActivity())
        {
            //   sharedPreference.language = it.response?.language.toString()
            showToast(requireContext(), it.message.toString())

        }
        viewModel.responseNotificationList.observe(requireActivity())
        {
            if (it.response?.is_unread_count != 0)
            {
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

        m2ViewModel.homePageRes.observe(requireActivity()) {
            if (it.response?.banner_list?.size == 0) {
                binding.bannerImage.visibility = View.GONE
                binding.dotsIndicator.visibility = View.GONE
            }
            it.response?.banner_list?.let {
                mBannerList.addAll(it)
                viewPagerPlusIndicator(it)
            }
            it.response?.latest_product_list?.let {
                val filteredList = it.filter {
                    it.is_available == true
                } as ArrayList
                binding.rvCourse.adapter = LatestItemAdapter(
                    requireContext(),
                    filteredList,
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


        m2ViewModel.notifyRes.observe(requireActivity()) {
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
        notifyBottomSheett(id)
        /* val params = HashMap<Any?, Any?>()
         params[Enums.product_id.toString()] = id
         params[Enums.email.toString()] = sharedPreference.email_id
         params[Enums.device_token.toString()] = sharedPreference.deviceToken
         m2ViewModel.notifyProduct(sharedPreference.accessToken, sharedPreference.language, params)*/
    }

    override fun showMessage() {
        CommonUtils.removeFragment(requireActivity().supportFragmentManager, TAG)
        messageDialog.show(requireActivity().supportFragmentManager, TAG)
    }

    private fun notifyBottomSheett(id: String) {
        val customDialog = Dialog(requireContext())
        customDialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        customDialog.setContentView(R.layout.notify_layout)
        customDialog?.setCanceledOnTouchOutside(false)
        customDialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        val layoutParams = WindowManager.LayoutParams()
        layoutParams.copyFrom(customDialog.window?.attributes)
        layoutParams.width = WindowManager.LayoutParams.MATCH_PARENT
        customDialog.window?.attributes = layoutParams
        layoutParams.gravity = Gravity.BOTTOM
        customDialog.window?.attributes = layoutParams
        val back = customDialog.findViewById<TextView>(R.id.backNotify)
        val tvSubmitNoty = customDialog.findViewById<TextView>(R.id.tvSubmitNoty)
        val etEmailNoty = customDialog.findViewById<TextView>(R.id.etEmailNoty)
        back?.setOnClickListener {
            customDialog.dismiss()
        }
        tvSubmitNoty.setOnClickListener {
            if (etEmailNoty.text.isNullOrEmpty()) {
                showToast(context, "please enter email")
            } else {
                val params = HashMap<Any?, Any?>()
                params[Enums.product_id.toString()] = id
                params[Enums.email.toString()] = etEmailNoty.text.toString()
                params[Enums.device_token.toString()] = sharedPreference.deviceToken
                m2ViewModel.notifyProduct(
                    sharedPreference.accessToken,
                    sharedPreference.language,
                    params
                )
                customDialog.dismiss()
            }
        }
        customDialog.show()
    }


}