package com.sugerplus.ui.order

import com.google.android.material.tabs.TabLayout
import com.sugerplus.adapter.ProductViewPagerAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityMyOrderBinding
import com.sugerplus.ui.product.ProductDescriptionFragment
import com.sugerplus.ui.product.ProductReviewFragment

class MyOrderActivity : BaseActivity<ActivityMyOrderBinding>() {

    override fun getViewBinding(): ActivityMyOrderBinding {
     return ActivityMyOrderBinding.inflate(layoutInflater)
    }

    override fun initViews() {

        binding.myOrderTableLayout.addTab(binding.myOrderTableLayout.newTab().setText("On-going Orders"))
        binding.myOrderTableLayout.addTab(binding.myOrderTableLayout.newTab().setText("Past Orders"))
        val viewPagerAdapter = ProductViewPagerAdapter(this)
        viewPagerAdapter.addFragment(OnGoingOrderFragment())
        viewPagerAdapter.addFragment(PastOrderFragment())
        binding.myOrderViewPager.adapter = viewPagerAdapter
        binding.myOrderTableLayout.addOnTabSelectedListener(object : TabLayout.OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                binding.myOrderViewPager.currentItem = tab.position
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

    }

    override fun initControl() {

    }

    override fun observer() {

    }
}