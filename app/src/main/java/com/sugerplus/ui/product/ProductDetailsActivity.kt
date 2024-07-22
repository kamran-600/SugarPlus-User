package com.sugerplus.ui.product

import android.annotation.SuppressLint
import android.app.AlertDialog
import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Build
import android.util.Log
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.Window
import android.view.WindowManager
import android.webkit.WebView
import android.widget.ImageView
import android.widget.TextView
import androidx.annotation.RequiresApi
import androidx.core.content.ContextCompat
import androidx.core.view.isVisible
import androidx.core.view.marginLeft
import androidx.core.view.marginStart
import androidx.lifecycle.ViewModelProvider
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
import com.bumptech.glide.Glide
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayout.OnTabSelectedListener
import com.sugerplus.R
import com.sugerplus.R.id.productImageWebView
import com.sugerplus.adapter.ProductImagesAdapter
import com.sugerplus.adapter.ProductSizeAdapter
import com.sugerplus.adapter.ProductVariantAdapter
import com.sugerplus.adapter.ProductViewPagerAdapter
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityProductDetailsBinding
import com.sugerplus.databinding.ProductImageLayoutBinding
import com.sugerplus.response.Varient
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.ui.webView.WebViewActivity
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.moveActivity
import com.sugerplus.util.roundOffDecimalWithOne
import com.sugerplus.util.showToast
import com.sugerplus.util.showToastMessage
import com.sugerplus.viewmodel.M2ViewModel


class ProductDetailsActivity : BaseActivity<ActivityProductDetailsBinding>(),
    ProductImagesAdapter.ImageClickListener, ProductSizeAdapter.SizeClickListener,
    ProductVariantAdapter.VariantListener {
    lateinit var viewModel: M2ViewModel
    private val TAG = ProductDetailsActivity::class.java.simpleName
    private var isFavorite = false
    private var product_id = ""
    private var size: String = ""
    private var varient_id: String = ""
    var productImage  = ""
    private lateinit var variantAdapter: ProductVariantAdapter
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(Enums.recommendation.toString(), getString(R.string.login_first))
    }
    private lateinit var imagesAdapter: ProductImagesAdapter
    override fun getViewBinding(): ActivityProductDetailsBinding {
        return ActivityProductDetailsBinding.inflate(layoutInflater)
    }
    var bottomSheetFilterDialog: BottomSheetDialog? = null

    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(this, sharedPreference.language)
    }

    fun showDialog(context: Context,url:String)
    {
        val binding = ProductImageLayoutBinding.inflate(LayoutInflater.from(context))
        val mBuilder = AlertDialog.Builder(context)
            .setView(binding.root)
            .create()
        mBuilder.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        mBuilder.setCancelable(true)
        mBuilder.show()


    }


    private fun bottomSheetFilterDialog(url: String) {
        val bottomSheetFilterDialog = BottomSheetDialog(this)
        val view = layoutInflater.inflate(R.layout.product_image_layout, null)
        bottomSheetFilterDialog.setContentView(view)

        val btnClosed = view.findViewById<ImageView>(R.id.btnClosed)
        val webView = view.findViewById<WebView>(productImageWebView)
        webView.settings.javaScriptEnabled = true
        webView.loadUrl("https://sugarplusbucket.s3.me-central-1.amazonaws.com/Uploads/Admin/2024/7/12/1720798212786_1-500x500.jpg")

        btnClosed.setOnClickListener {
            bottomSheetFilterDialog.dismiss()
        }

        bottomSheetFilterDialog.show()
    }




    @RequiresApi(Build.VERSION_CODES.R)
    override fun initViews() {
        binding.imageView6.setOnClickListener {
            WebViewActivity.productImage = productImage
            moveActivity(WebViewActivity::class.java)
        }

        if (sharedPreference.language == "ar")
        {
            binding.tvBack.setCompoundDrawablesWithIntrinsicBounds(
                null, null, resources.getDrawable(
                    R.drawable.pink_arrow
                ), null
            )
        }
        binding.imageView5.setOnClickListener {
            val intent = Intent(Intent.ACTION_SEND)
            intent.setType("text/plain")
            intent.putExtra(Intent.EXTRA_SUBJECT, R.string.app_name)
            intent.putExtra(Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=com.sugerplus")
            startActivity(Intent.createChooser(intent, "choose one"))
        }
        CommonUtils.changeStatusBar(this@ProductDetailsActivity)
        product_id = intent.getStringExtra(Enums.id.toString()).toString()
        viewModel = ViewModelProvider(this)[M2ViewModel::class.java]
        val params = HashMap<Any?, Any?>()
        params[Enums.product_id.toString()] = product_id
        viewModel.getProductDetails(sharedPreference.accessToken, sharedPreference.language, params)

        // todo  viewpager
        val descriptionFragment = ProductDescriptionFragment.newInstance(product_id)
        val reviewFragment = ProductReviewFragment.newInstance(product_id)
        binding.tableLayout.addTab(
            binding.tableLayout.newTab().setText(getString(R.string.product_description))
        )
        binding.tableLayout.addTab(binding.tableLayout.newTab().setText(getString(R.string.review)))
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
        variantAdapter = ProductVariantAdapter(this@ProductDetailsActivity)
        binding.rvShadeColor.adapter = variantAdapter

    }

    override fun initControl() {
        binding.tvBack.setOnClickListener {
            finish()
        }

        binding.btnBuyNow.setOnClickListener {
            if (size.isNullOrEmpty()) {
                showToastMessage(getString(R.string.please_select_size))
            } else {
                val intent = Intent(this, HomeActivity::class.java)
                intent.putExtra(Enums.redirected_from.toString(), Enums.buy_now.toString())
                intent.putExtra(Enums.product_id.toString(), product_id)
                intent.putExtra(Enums.varient_id.toString(), varient_id)
                intent.putExtra(Enums.size.toString(), size)
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                intent.putExtra("show", "show")
                startActivity(intent)
            }
        }

        binding.imgFavorite.setOnClickListener {
            if (sharedPreference.accessToken.isEmpty()) {
                CommonUtils.removeFragment(supportFragmentManager, TAG)
                messageDialog.show(supportFragmentManager, TAG)
                return@setOnClickListener
            }
            val params = HashMap<Any?, Any?>()
            params[Enums.product_id.toString()] = product_id
            viewModel.addRemoveFavorite(
                sharedPreference.accessToken,
                sharedPreference.language,
                params
            )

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

        binding.btnAddToBag.setOnClickListener {
            if (varient_id.isEmpty()) {
                showToastMessage(getString(R.string.plz_select_color))
            } else if (size.isNullOrEmpty()) {
                showToastMessage(getString(R.string.plz_select_size))
            } else {
                val params1 = HashMap<Any?, Any?>()
                params1[Enums.product_id] = product_id
                params1[Enums.size] = size
                params1[Enums.varient_id] = varient_id
                params1[Enums.device_token.toString()] = sharedPreference.deviceToken
                viewModel.addToCart(
                    sharedPreference.accessToken,
                    sharedPreference.language,
                    params1
                )
            }
        }
    }

    @SuppressLint("SuspiciousIndentation", "StringFormatMatches", "StringFormatInvalid")
    override fun observer() {
        viewModel.notifyRes.observe(this@ProductDetailsActivity) {
            showToast("Product notify successfully")
        }
        viewModel.progress.observe(this@ProductDetailsActivity) {
            if (it) binding.progressCircular.visibility =
                View.VISIBLE else binding.progressCircular.visibility = View.INVISIBLE
        }
        viewModel.addFavoritesRes.observe(this) {
            //   Toast.makeText(this,it.message, Toast.LENGTH_SHORT).show()
        }
        viewModel.error.observe(this@ProductDetailsActivity) {
            ErrorUtil.handlerGeneralError(this, it)
        }
        viewModel.productDetailsRes.observe(this@ProductDetailsActivity) {
            binding.apply {
                layoutProduct.visibility = View.VISIBLE
                btnAddToBag.visibility = View.VISIBLE
                btnBuyNow.visibility = View.VISIBLE
            }
            try {
                it.response?.let { product ->
                    if (product.is_available == true) {
                        binding.btnBuyNow.isVisible = true
                        binding.btnAddToBag.isVisible = true
                        binding.btnNotify.isVisible = false
                    } else {
                        binding.btnBuyNow.isVisible = false
                        binding.btnAddToBag.isVisible = false
                        binding.btnNotify.isVisible = true
                        if (binding.btnNotify.isVisible) {
                            binding.btnNotify.setOnClickListener {
                                if (sharedPreference.accessToken.isEmpty()) {
                                    messageDialog.show(supportFragmentManager, TAG)
                                } else
                                    notifyBottomSheett()

                            }
                        }
                    }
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
                    if (sharedPreference.language == "ar") {
                        binding.tvName.text = product.name_ar
                        binding.tvSubtitle.text = product.subtitle_ar.toString()
                    } else {
                        binding.tvName.text = product.name.toString()
                        binding.tvSubtitle.text = product.subtitle.toString()
                    }
                    if (product.varient?.first()?.shade != "" && product.varient?.first()?.shade!="0") {
                        binding.tvShade.text = product.varient?.first()?.shade
                    } else {
                        binding.textView31.visibility = View.GONE

                    }

                    if (product.avg_rating != null) {
                        if (product.avg_rating == 0.0) {
                            binding.tvRating.text = "0"
                        } else
                            binding.tvRating.text =
                                "${product.avg_rating.roundOffDecimalWithOne() ?: 0}"
                    }
                    if (product.mrp != product.selling_price) {
                        binding.tvMrp.text =
                            "${resources.getString(R.string.sarr)} ${product.mrp?.toInt()}"
                        binding.tvSelingPrice.text =
                            "${resources.getString(R.string.sarr)} ${product.selling_price?.toFloat()}"
                    } else {
                        binding.tvSelingPrice.text =
                            "${resources.getString(R.string.sarr)} ${product.selling_price?.toFloat()}"
                        binding.tvSelingPrice.setTextColor(resources.getColor(R.color.black))
                    }
                    if (product.discount?.toInt() != 0) {
                        binding.tvDiscount.text =
                            "${resources.getString(R.string.offnn)+" "}${product.discount} %"
                    } else {
                        binding.tvDiscount.visibility = View.GONE
                    }

                    val variantColors = product.varient?.map { it.color }
                    if (!variantColors.isNullOrEmpty() && variantColors.any { it != "" }) {
                        binding.rvShadeColor.visibility = View.VISIBLE
                    } else {
                        binding.rvShadeColor.visibility = View.GONE
                    }

                    product.varient?.let { it1 ->
                        variantAdapter.setData(it1)
                        variantAdapter.setListener(this)
                        it1.first().size?.let { it2 ->

                            // size = it2.size.toString()
                            val sizeAdapter = ProductSizeAdapter(this@ProductDetailsActivity)
                            sizeAdapter.setData(it2)
                            sizeAdapter.setListener(this@ProductDetailsActivity)
                            binding.rvSize.adapter = sizeAdapter
                        }
                    }
                    product.varient?.let { it1 ->
                        imagesAdapter = ProductImagesAdapter(
                            this@ProductDetailsActivity,
                            getModify(it1)
                        )
                    }

                    imagesAdapter?.setListener(this@ProductDetailsActivity)
                    binding.rvImage.adapter = imagesAdapter
                    varient_id = product.varient?.first()?._id ?: ""
                     productImage  = product.varient?.first()?.image.toString()
                    Glide.with(this@ProductDetailsActivity).load(product.varient?.first()?.image)
                        .into(binding.imageView6)
                    binding.tvShade.setTextColor(Color.parseColor(product.varient?.first()?.color))
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

        }

        viewModel.addToCartRes.observe(this) {
            //showToast(it.message.toString())
            val intent = Intent(this, HomeActivity::class.java)
            intent.putExtra(Enums.redirected_from.toString(), Enums.add_to_bag.toString())
            intent.putExtra(Enums.category.toString(), "")
            startActivity(intent)
            finish()
            //showToastMessage(it.message ?: "Added successfully")
        }
    }

    private fun getModify(it1: List<Varient>): List<String> {
        val lis = ArrayList<String>()
        it1.forEach {
            lis.add(it.image ?: "")
        }
        return lis
    }

    override fun onItemClickListener(image: String) {
        Glide.with(this@ProductDetailsActivity).load(image)
            .into(binding.imageView6)
    }


    override fun onSizeClick(sizeX: String) {
        size = sizeX
    }

    override fun onVariantClick(variant: Varient, position: Int) {
        varient_id = variant._id ?: ""
        binding.tvShade.text = variant.shade
        // size = variant.size?.first()?.size.toString()
        binding.tvShade.setTextColor(Color.parseColor(variant.color))
        Log.e(TAG, "onVariantClick: ${variant.shade}")
        val sizeAdapter = ProductSizeAdapter(this@ProductDetailsActivity)
        sizeAdapter.setListener(this@ProductDetailsActivity)
        variant.size?.let {
            sizeAdapter.setData(it)
        }
        binding.rvSize.adapter = sizeAdapter
        Glide.with(this).load(variant.image.toString()).into(binding.imageView6)
        imagesAdapter.updateSelectedPosition(position)

    }

    private fun notifyBottomSheett() {
        val customDialog = Dialog(this)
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
                showToast("please enter email")
            } else {
                val params = HashMap<Any?, Any?>()
                params[Enums.product_id.toString()] = product_id
                params[Enums.email.toString()] = etEmailNoty.text.toString()
                params[Enums.device_token.toString()] = sharedPreference.deviceToken
                viewModel.notifyProduct(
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
