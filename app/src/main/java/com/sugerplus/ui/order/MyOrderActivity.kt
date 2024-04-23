package com.sugerplus.ui.order

import android.os.Build
import android.view.WindowInsetsController
import androidx.annotation.RequiresApi
import androidx.viewpager2.widget.ViewPager2
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.android.material.tabs.TabLayout
import com.sugerplus.R
import com.sugerplus.adapter.ProductViewPagerAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityMyOrderBinding
import com.sugerplus.ui.product.ProductDescriptionFragment
import com.sugerplus.ui.product.ProductReviewFragment

class MyOrderActivity : BaseActivity<ActivityMyOrderBinding>() {
    val pastOrderFragment = PastOrderFragment.newInstance()

    override fun getViewBinding(): ActivityMyOrderBinding {
        return ActivityMyOrderBinding.inflate(layoutInflater)
    }

    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(this, sharedPreference.language)
    }

    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        if (sharedPreference.language=="ar"){
            binding.backBtn.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(R.drawable.pink_arrow),null)

        }
        window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
        binding.myOrderTableLayout.addTab(
            binding.myOrderTableLayout.newTab().setText(getString(R.string.on_going_orders))
        )
        binding.myOrderTableLayout.addTab(
            binding.myOrderTableLayout.newTab().setText(getString(R.string.past_orders))
        )
        val viewPagerAdapter = ProductViewPagerAdapter(this)
        viewPagerAdapter.addFragment(OnGoingOrderFragment())
        viewPagerAdapter.addFragment(pastOrderFragment)
        binding.myOrderViewPager.adapter = viewPagerAdapter
        binding.myOrderTableLayout.addOnTabSelectedListener(object :
            TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                binding.myOrderViewPager.currentItem = tab.position
                /* if (tab.position == 1) {
                     pastOrderFragment.callApi()
                 }*/
            }
            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {
            }
        })
        binding.myOrderViewPager.registerOnPageChangeCallback(object :
            ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                /* if (position == 1) {
                     pastOrderFragment.callApi()
                 }*/
                binding.myOrderTableLayout.selectTab(binding.myOrderTableLayout.getTabAt(position))
            }
        })
    }
    override fun initControl() {
        binding.backBtn.setOnClickListener {
            finish()
        }

    }

    override fun observer() {

    }
}