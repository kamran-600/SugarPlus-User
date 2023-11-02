package com.sugerplus.ui.home

import android.os.Bundle
import android.os.Handler
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2
import com.sugerplus.R
import com.sugerplus.adapter.LatestItemAdapter
import com.sugerplus.adapter.RecommendationsItemAdapter
import com.sugerplus.adapter.ViewPagerBannerAdapter
import com.sugerplus.databinding.FragmentHomeBinding
import com.sugerplus.response.BannerResponse
import com.sugerplus.viewmodel.M2ViewModel


class HomeFragment : Fragment(), View.OnClickListener {
    lateinit var binding: FragmentHomeBinding
    lateinit var m2ViewModel: M2ViewModel
    private var mBannerList = ArrayList<BannerResponse.Response>()
    private lateinit var adapter: ViewPagerBannerAdapter
    private var numPages = 0
    var handler: Handler? = Handler()
    private var currentPageBannerTop = 0
    val DELAY_MS: Long = 3000



    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentHomeBinding.inflate(layoutInflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initview()
        initcontrol()
        observer()
    }

    private fun initview() {
        m2ViewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        m2ViewModel.banner_list()
        m2ViewModel.category_list()
        binding.rvCourseFeatured.adapter = RecommendationsItemAdapter()

    }

    private fun initcontrol() {

    }

    private fun observer() {
        m2ViewModel.bannerResponse.observe(viewLifecycleOwner)
        {

            if (it.response!!.isEmpty())
            {
                binding.bannerImage.visibility=View.GONE
            }

            mBannerList.addAll(it.response!!)
            viewPagerPlusIndicator(it.response)

        }
        m2ViewModel.categoryListResponse.observe(viewLifecycleOwner)
        {
            binding.rvCourse.adapter = LatestItemAdapter(requireContext(), it.response?: arrayListOf(),object :LatestItemAdapter.onSelect{
                override fun onClick(id: String) {
                    (activity as HomeActivity).catId=id
                    (activity as HomeActivity).moveToCat()
                }

            })

        }

    }

    override fun onClick(v: View?) {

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
        numPages = adapter.itemCount!!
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
                if (binding.bannerImage.currentItem < mBannerList!!.size - 1) {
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


    fun remove() {

    }


}