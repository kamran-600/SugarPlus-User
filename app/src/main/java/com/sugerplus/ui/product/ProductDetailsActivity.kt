package com.sugerplus.ui.product

import android.util.Log
import android.view.View
import androidx.core.content.ContextCompat
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
import com.bumptech.glide.Glide
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener
import com.sugerplus.R
import com.sugerplus.adapter.ProductImagesAdapter
import com.sugerplus.adapter.ProductSizeAdapter
import com.sugerplus.adapter.ProductViewPagerAdapter
import com.sugerplus.adapter.ShadeColorAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityProductDetailsBinding
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel


class ProductDetailsActivity : BaseActivity<ActivityProductDetailsBinding>(),
    ProductImagesAdapter.ImageClickListener, ProductSizeAdapter.SizeClickListener {
    lateinit var viewModel: M2ViewModel
    private val TAG = ProductDetailsActivity::class.java.simpleName
    private var isFavorite = false
    private var product_id = ""
    private var size: String = ""
    private var varient_id: String = ""
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(Enums.recommendation.toString(), getString(R.string.login_first))
    }


    override fun getViewBinding(): ActivityProductDetailsBinding {
        return ActivityProductDetailsBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        product_id = intent.getStringExtra(Enums.id.toString()).toString()
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = product_id
        viewModel.getProductDetails(sharedPreference.accessToken, params)

        // todo  viewpager
        val descriptionFragment = ProductDescriptionFragment.newInstance(product_id, "")
        val reviewFragment = ProductReviewFragment.newInstance("", "uutu")
        binding.tableLayout.addTab(binding.tableLayout.newTab().setText("Product Description"))
        binding.tableLayout.addTab(binding.tableLayout.newTab().setText("Review"))
        val viewPagerAdapter = ProductViewPagerAdapter(this)
        viewPagerAdapter.addFragment(descriptionFragment)
        viewPagerAdapter.addFragment(reviewFragment)
        binding.viewPager2.adapter = viewPagerAdapter
        binding.tableLayout.addOnTabSelectedListener(object : OnTabSelectedListener {
            override fun onTabSelected(tab: TabLayout.Tab) {
                binding.viewPager2.currentItem = tab.position
            }

            override fun onTabUnselected(tab: TabLayout.Tab) {}
            override fun onTabReselected(tab: TabLayout.Tab) {}
        })

        binding.viewPager2.registerOnPageChangeCallback(object : OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                binding.tableLayout.selectTab(binding.tableLayout.getTabAt(position))
            }
        })


        // todo shade color adapter
        val shadeAdapter = ShadeColorAdapter(this@ProductDetailsActivity)
        binding.rvShadeColor.adapter = shadeAdapter

        binding.btnAddToBag.setOnClickListener {
            val params1 = HashMap<Any?, Any?>()
            params1[Enums.product_id] = product_id
            params1[Enums.size] = size
            params1[Enums.varient_id] = varient_id
            viewModel.addToCart(sharedPreference.accessToken, params1)
        }

    }


    override fun initControl() {
        binding.tvBack.setOnClickListener {
            finish()
        }

        binding.imgFavorite.setOnClickListener {
            if (sharedPreference.accessToken.isEmpty()) {
                CommonUtils.removeFragment(supportFragmentManager, TAG)
                messageDialog.show(supportFragmentManager, TAG)
                return@setOnClickListener
            }
            val params = HashMap<Any?, Any?>()
            params[Enums.product_id.toString()] = product_id
            viewModel.addRemoveFavorite(sharedPreference.accessToken, params)

            if (isFavorite) {
                binding.imgFavorite.setImageDrawable(
                    ContextCompat.getDrawable(
                        this,
                        R.drawable.ic_heart_bg_off
                    )
                )
                isFavorite = false
            } else {
                binding.imgFavorite.setImageDrawable(
                    ContextCompat.getDrawable(
                        this,
                        R.drawable.ic_heartfill_bg_on
                    )
                )
                isFavorite = true
            }
        }
    }

    override fun observer() {
        viewModel.progress.observe(this@ProductDetailsActivity) {
            if (it) binding.progressCircular.visibility =
                View.VISIBLE else binding.progressCircular.visibility = View.INVISIBLE
        }

        viewModel.error.observe(this@ProductDetailsActivity) {
            ErrorUtil.handlerGeneralError(this, it)
            /*if (it.message?.trim() == "HTTP 405 Method Not Allowed") {
                CommonUtils.logoutUser(this)
            }
            Log.e(TAG, "observer: $it")*/
        }

        viewModel.productDetailsRes.observe(this@ProductDetailsActivity) {
            try {
                it.response?.let { product ->
                    isFavorite = product.is_favourite ?: false
                    Log.e(TAG, "observer: ${product.is_favourite}")
                    if (product.is_favourite == true) {
                        binding.imgFavorite.setImageDrawable(
                            ContextCompat.getDrawable(
                                this,
                                R.drawable.ic_heartfill_bg_on
                            )
                        )
                    } else {
                        binding.imgFavorite.setImageDrawable(
                            ContextCompat.getDrawable(
                                this,
                                R.drawable.ic_heart_bg_off
                            )
                        )

                    }

                    binding.tvName.text = product.name.toString()
                    binding.tvSubtitle.text = product.subtitle.toString()
                    binding.tvShade.text = product.varient?.first()?.shade
                    binding.tvSelingPrice.text = "$${product.selling_price}"
                    binding.tvMrp.text = "$${product.mrp}"
                    binding.tvDiscount.text = "${product.discount}% OFF"
                    val imagesAdapter = product.varient?.first()?.images?.let { it1 ->
                        ProductImagesAdapter(
                            this@ProductDetailsActivity,
                            it1
                        )
                    }
                    imagesAdapter?.setListener(this@ProductDetailsActivity)
                    binding.rvImage.adapter = imagesAdapter
                    varient_id = product.varient?.first()?._id ?: ""
                    val sizeAdapter = product.varient?.first()?.size?.let { size1 ->
                        size = size1.first().size ?: ""
                        ProductSizeAdapter(
                            this@ProductDetailsActivity,
                            size1
                        )
                    }
                    sizeAdapter?.setListener(this@ProductDetailsActivity)
                    binding.rvSize.adapter = sizeAdapter

                    Glide.with(this@ProductDetailsActivity).load(product.title_image)
                        .into(binding.imageView6)
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        viewModel.addToCartRes.observe(this) {
            showToastMessage(it.message ?: "Added successfully")
        }
    }

    override fun onItemClickListener(image: String) {
        Glide.with(this@ProductDetailsActivity).load(image)
            .into(binding.imageView6)
    }

    override fun onSizeClick(size: String) {
        this.size = size
    }
}