package com.sugerplus.ui.home

import androidx.fragment.app.Fragment
import com.google.android.gms.common.internal.service.Common
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityHomeBinding
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.CommonUtils
import com.sugerplus.util.Enums
import com.sugerplus.util.showToastMessage
import java.util.logging.Handler

class HomeActivity : BaseActivity<ActivityHomeBinding>() {
    var catId = ""
    private val homeFragment = HomeFragment()
    private val accountFragment = AccountFragment()
    private val categoriesFragment = CategoriesFragment()
    private val favoriteProductFragment = FavoriteProductFragment.newInstance("ff", "hiehh")
    private val bagFragment = BagFragment.newInstance("tt", "yyyr")
    private var doubleClick = false
    private val TAG = HomeActivity::class.java.simpleName
    private val messageDialog: MessageDialog by lazy {
        MessageDialog.newInstance(Enums.recommendation.toString(), getString(R.string.login_first))
    }

    override fun getViewBinding(): ActivityHomeBinding {
        return ActivityHomeBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        binding.bottomNavigationView.itemIconTintList = null
        replaceFragment(homeFragment)
    }

    override fun initControl() {
        /*  onBackPressedDispatcher.addCallback(
              this,
              object : OnBackPressedCallback(true)*//* lifecycle owner *//* {
                override fun handleOnBackPressed() {

                }
            })*/

        binding.bottomNavigationView.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.menu_item1 -> {
                    replaceFragment(homeFragment)
                }

                R.id.menu_item2 -> {
                    catId = ""
                    replaceFragment(categoriesFragment)
                }

                R.id.menu_item3 -> {
                    if (sharedPreference.accessToken.isEmpty()) {
                        CommonUtils.removeFragment(supportFragmentManager, TAG)
                        messageDialog.show(supportFragmentManager, TAG)
                        return@setOnNavigationItemSelectedListener true
                    }
                    replaceFragment(favoriteProductFragment)
                }

                R.id.menu_item4 -> {
                    replaceFragment(bagFragment)
                }

                R.id.menu_item5 -> {
                    replaceFragment(accountFragment)
                }
            }
            true
        }


    }

    override fun observer() {
    }


    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(binding.framelHome.id, fragment)
            .commitAllowingStateLoss()
    }

    override fun onBackPressed() {
        if (doubleClick) {
            finish()
        } else {
            var fragment = supportFragmentManager.findFragmentById(R.id.framelHome)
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

    }


}