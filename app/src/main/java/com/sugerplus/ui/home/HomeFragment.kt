package com.sugerplus.ui.home

import android.content.Intent
import android.os.Handler
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.sugerplus.adapter.LatestItemAdapter
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.ViewPagerBannerAdapter
import com.sugerplus.base.BaseFragment
import com.sugerplus.databinding.FragmentHomeBinding
import com.sugerplus.response.BannerResponse
import com.sugerplus.response.ProductDetails
import com.sugerplus.ui.product.SearchProductActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.viewmodel.M2ViewModel


class HomeFragment : BaseFragment<FragmentHomeBinding>() {
    lateinit var m2ViewModel: M2ViewModel
    private var mBannerList = ArrayList<BannerResponse.Response>()
    private lateinit var adapter: ViewPagerBannerAdapter
    private var numPages = 0
    var handler: Handler? = Handler()
    private var currentPageBannerTop = 0
    val DELAY_MS: Long = 3000
    val list = ArrayList<ProductDetails>()


    override fun getViewBinding(container: ViewGroup?): FragmentHomeBinding {
        return FragmentHomeBinding.inflate(layoutInflater, container, false)
    }


    override fun initViews() {
        val token = sharedPreference.accessToken
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        m2ViewModel.banner_list(token)
        m2ViewModel.category_list(token)

        binding.rvCourseFeatured.adapter = RecommendationsItemAdapter(requireContext(), list,Enums.product.toString())
    }

    override fun initControl() {
        binding.searchBox.setOnClickListener {
         if (sharedPreference.isLogin)
            startActivity(Intent(requireContext(),SearchProductActivity::class.java))
        }
    }


    override fun observer() {

        m2ViewModel.error.observe(requireActivity()){
            if (it.message?.trim()=="HTTP 405 Method Not Allowed"){
                CommonUtils.logoutUser(requireContext())
            }

        }

        m2ViewModel.progress.observe(requireActivity()){
            if (it) binding.progressBar11.visibility = View.VISIBLE else binding.progressBar11.visibility=View.INVISIBLE

        }
        m2ViewModel.bannerResponse.observe(viewLifecycleOwner) {

            if (it.response.isEmpty()) {
                binding.bannerImage.visibility = View.GONE
            }

            mBannerList.addAll(it.response)
            viewPagerPlusIndicator(it.response)

        }
        m2ViewModel.categoryListResponse.observe(viewLifecycleOwner) {
            binding.rvCourse.adapter = LatestItemAdapter(
                requireContext(),
                it.response ?: arrayListOf(),
                object : LatestItemAdapter.onSelect {
                    override fun onClick(id: String) {
                        (activity as HomeActivity).catId = id
                        (activity as HomeActivity).moveToCat()
                    }

                })

        }

    }


    override fun onPause() {
        super.onPause()
        handler?.removeCallbacks(runnable)
    }


    private fun viewPagerPlusIndicator(bannerList: ArrayList<BannerResponse.Response>) {
        if (mBannerList.isEmpty()) {
            binding.dotsIndicator.visibility = View.GONE
        } else {
            adapter = ViewPagerBannerAdapter(requireContext(), bannerList)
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
            if (binding.bannerImage != null) {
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
    }


}