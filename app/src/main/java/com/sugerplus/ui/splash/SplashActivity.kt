package com.sugerplus.ui.splash

import android.annotation.SuppressLint
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Handler
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySplashBinding
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.moveActivity

@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding>() {
    private val SPLASH_TIME_OUT = 2000L // 2 seconds


    override fun getViewBinding(): ActivitySplashBinding {
        return ActivitySplashBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        window.setFlags(512, 512)
        Handler(mainLooper).postDelayed({
            moveActivity(HomeActivity::class.java)
            finish()
        }, SPLASH_TIME_OUT)
    }

    override fun initControl() {

    }

    override fun observer() {

    }
}