package com.sugerplus.ui.home

import android.util.Log
import androidx.core.view.get
import androidx.fragment.app.Fragment
import com.dietstationrestaurant.Localization.LocaleHelper
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityHomeBinding
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.util.showToastMessage
import retrofit2.http.POST
import java.text.FieldPosition

class HomeActivity : BaseActivity<ActivityHomeBinding>() {
    var catId = ""
    var position = 0
    private val homeFragment = HomeFragment()
    private val accountFragment = AccountFragment()
    private val categoriesFragment = CategoriesFragment()
    private val favoriteProductFragment = FavoriteProductFragment.newInstance("ff", "hiehh")
    private lateinit var bagFragment: BagFragment
    private var doubleClick = false
    private val TAG = HomeActivity::class.java.simpleName
    private var redirected_from = ""
    private var variant_id = ""
    var buNow = false
    private var product_id = ""
    private var size = ""
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(Enums.recommendation.toString(), getString(R.string.login_first))
    }

    override fun getViewBinding(): ActivityHomeBinding {
        return ActivityHomeBinding.inflate(layoutInflater)
    }
    override fun initViews() {
        setStatusBarTransparentNew()
        binding.bottomNavigationView.itemIconTintList = null
        redirected_from = intent.getStringExtra(Enums.redirected_from.toString()).toString()
        if (redirected_from == Enums.buy_now.toString() || redirected_from == Enums.add_to_bag.toString()) {
            variant_id = intent.getStringExtra(Enums.varient_id.toString()).toString()
            product_id = intent.getStringExtra(Enums.product_id.toString()).toString()
            size = intent.getStringExtra(Enums.size.toString()).toString()
            buNow = intent.hasExtra("show")
            bagFragment =
                BagFragment.newInstance(
                    redirected_from,
                    product_id,
                    variant_id,
                    size
                )
            replaceFragment(bagFragment)
            Log.e(TAG, "initViews: $size, $product_id, $variant_id")
            binding.bottomNavigationView.menu.findItem(R.id.menu_item4).isChecked = true
        }else if (intent.hasExtra("Account")){
            val ft = supportFragmentManager.beginTransaction()
            ft.replace(R.id.framelHome, accountFragment, "NewFragmentTag")
            ft.commit()
            ft.addToBackStack(null)
            val menuItem = binding.bottomNavigationView.menu.findItem(R.id.menu_item5)
            menuItem.isChecked = true
            bagFragment = BagFragment.newInstance(redirected_from, product_id, variant_id, size)

        }
        else {
            replaceFragment(homeFragment)
            bagFragment = BagFragment.newInstance(redirected_from, product_id, variant_id, size)
        }
    }
    override fun initControl() {
        binding.bottomNavigationView.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.menu_item1 -> {
                    replaceFragment(homeFragment)
                    buNow = false
                }
                R.id.menu_item2 -> {
                    catId = ""
                    buNow = false
                   position=0
                    replaceFragment(categoriesFragment)
                }
                R.id.menu_item3 -> {
                    buNow = false
                  /*  if (sharedPreference.accessToken.isEmpty()) {
                        CommonUtils.removeFragment(supportFragmentManager, TAG)
                        messageDialog.show(supportFragmentManager, TAG)
                        return@setOnNavigationItemSelectedListener true
                    }*/
                    replaceFragment(favoriteProductFragment)
                }
                R.id.menu_item4 -> {
                    buNow = false
                    bagFragment = BagFragment.newInstance("", product_id, variant_id, size)
                    replaceFragment(bagFragment)
                }

                R.id.menu_item5 -> {
                    buNow = false
                    replaceFragment(accountFragment)
                }
            }
            true
        }
    }

    override fun onResume() {
        super.onResume()
        LocaleHelper.setLocale(this, sharedPreference.language)

    }
    override fun observer() {
    }
    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(binding.framelHome.id, fragment)
            .commitAllowingStateLoss()
    }
    fun movetoCat(catId: String,position: Int = 0) {
        this.catId = catId
        this.position = position
        replaceFragment(categoriesFragment)
        binding.bottomNavigationView.menu.findItem(R.id.menu_item2).isChecked = true
    }
    override fun onBackPressed() {
        if (doubleClick) {
            finish()
        } else {
            val fragment = supportFragmentManager.findFragmentById(R.id.framelHome)
            when (fragment) {
                is CategoriesFragment -> {

                    replaceFragment(homeFragment)
                }
                is AccountFragment -> {
                    replaceFragment(homeFragment)
                }
                is FavoriteProductFragment -> {
                    replaceFragment(homeFragment)
                }
            }
            android.os.Handler(mainLooper).postDelayed({
                doubleClick = true
            }, 2000)
            showToastMessage(getString(R.string.pl_double_click))
        }
    } }