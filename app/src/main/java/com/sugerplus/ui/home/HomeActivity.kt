package com.sugerplus.ui.home

import androidx.fragment.app.Fragment
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityHomeBinding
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