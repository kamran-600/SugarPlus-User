package com.sugerplus.ui.splash

import android.annotation.SuppressLint
import android.net.Uri
import android.os.Handler
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySplashBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.moveActivity


@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding>() {

    override fun getViewBinding(): ActivitySplashBinding {
        return ActivitySplashBinding.inflate(layoutInflater)
    }

    override fun initViews() {


        try {
            val video =
                Uri.parse("android.resource://" + packageName + "/" + R.raw.splashv_video)
            binding.videoView.setVideoURI(video)
            binding.videoView.setOnCompletionListener {
                moveActivity(HomeActivity::class.java)
                finish()
            }
            binding.videoView.start()
        } catch (ex: Exception) {
            moveActivity(HomeActivity::class.java)
            finish()
        }

    }

    override fun initControl() {

    }

    override fun observer() {

    }
}