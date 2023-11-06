package com.sugerplus.ui.home

import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivityHomeBinding
import com.sugerplus.util.statusBarTransparentWithWhite

class HomeActivity : BaseActivity<ActivityHomeBinding>() {
    var catId = ""


    override fun getViewBinding(): ActivityHomeBinding {
        return ActivityHomeBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        statusBarTransparentWithWhite()
        binding.bottomNavigationView.itemIconTintList = null
        replaceFragment(HomeFragment())
    }

    override fun initControl() {
        onBackPressedDispatcher.addCallback(this,
            object : OnBackPressedCallback(true)/* lifecycle owner */ {
                override fun handleOnBackPressed() {
                    if ((supportFragmentManager.findFragmentById(R.id.framelHome) is HomeFragment)) {
                        (supportFragmentManager.findFragmentById(R.id.framelHome) as HomeFragment).remove()
                    } else
                        finish()
                }
            })
        binding.bottomNavigationView.setOnNavigationItemSelectedListener {
            when (it.itemId) {
                R.id.menu_item1 -> {
                    replaceFragment(HomeFragment())
                }

                R.id.menu_item2 -> {
                    catId = ""
                    replaceFragment(CategoriesFragment())
                }

                R.id.menu_item3 -> {
                    // replaceFragment(MatchRequestFragment())
                }

                R.id.menu_item4 -> {
                    // replaceFragment(MyRequestFragment())

                }

                R.id.menu_item5 -> {
                    replaceFragment(AccountFragment())
                }
            }
            true
        }

    }

    override fun observer() {
    }


    fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.framelHome, fragment).commit()
    }

    fun moveToCat() {
        replaceFragment(CategoriesFragment())
    }

}