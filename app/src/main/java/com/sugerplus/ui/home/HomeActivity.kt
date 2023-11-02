package com.sugerplus.ui.home

import android.graphics.Color
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.view.View
import android.view.WindowManager
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.Fragment
import com.sugerplus.R
import com.sugerplus.databinding.ActivityHomeBinding

class HomeActivity : AppCompatActivity() {
    lateinit var binding: ActivityHomeBinding
    var catId = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        statusBarTransparentWithWhite()
        binding.bottomNavigationView.itemIconTintList = null
        replaceFragment(HomeFragment())
        initView()
    }

    private fun initView() {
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

    fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction().replace(R.id.framelHome, fragment).commit()
    }


    fun AppCompatActivity.statusBarTransparentWithWhite() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            window.apply {
                clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
                addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
                decorView.systemUiVisibility = View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                statusBarColor = Color.TRANSPARENT
            }
        }
    }

    fun moveToCat() {
        replaceFragment(CategoriesFragment())
    }

}