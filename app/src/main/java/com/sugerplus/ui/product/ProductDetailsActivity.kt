package com.sugerplus.ui.product

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityProductDetailsBinding

class ProductDetailsActivity : BaseActivity<ActivityProductDetailsBinding>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_details)
    }

    override fun getViewBinding(): ActivityProductDetailsBinding {
        return ActivityProductDetailsBinding.inflate(layoutInflater)
    }

    override fun initViews() {
    }

    override fun initControl() {
    }

    override fun observer() {
    }
}