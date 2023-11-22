package com.sugerplus.ui.home

import androidx.fragment.app.Fragment
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityHomeBinding

class HomeActivity : BaseActivity<ActivityHomeBinding>() {
    var catId = ""
    val homeFragment = HomeFragment()
    val accountFragment = AccountFragment()
    val categoriesFragment = CategoriesFragment()
    val favoriteProductFragment=FavoriteProductFragment.newInstance("ff","hiehh")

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
                    if ((supportFragmentManager.findFragmentById(R.id.framelHome) is HomeFragment)) {
                        //  (supportFragmentManager.findFragmentById(R.id.framelHome) as HomeFragment).remove()
                    } else finish()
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
                    // replaceFragment(MyRequestFragment())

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

    fun moveToCat() {
        replaceFragment(categoriesFragment)
    }



}