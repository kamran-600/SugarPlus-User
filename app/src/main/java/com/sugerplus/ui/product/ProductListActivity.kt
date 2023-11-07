package com.sugerplus.ui.product

import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityProductListBinding

class ProductListActivity : BaseActivity<ActivityProductListBinding>() {


    override fun getViewBinding(): ActivityProductListBinding {
        return ActivityProductListBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {
    }
}