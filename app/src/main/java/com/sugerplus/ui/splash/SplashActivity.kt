package com.sugerplus.ui.splash

import android.annotation.SuppressLint
import android.net.Uri
import android.util.Log
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.messaging.FirebaseMessaging
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.sugerplus.R
import com.sugerplus.base.BaseActivity
import com.sugerplus.databinding.ActivitySplashBinding
import com.sugerplus.ui.home.HomeActivity
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.moveActivity


@SuppressLint("CustomSplashScreen")
class SplashActivity : BaseActivity<ActivitySplashBinding>() {
    private val TAG = SplashActivity::class.java.simpleName

    override fun getViewBinding(): ActivitySplashBinding {
        return ActivitySplashBinding.inflate(layoutInflater)
    }

    override fun initViews() {
        FirebaseMessaging.getInstance().token.addOnCompleteListener(OnCompleteListener { task ->
            if (task.isSuccessful) {
                // Get new FCM registration token
                val token = task.result
                Log.e(TAG, "DEVICE_TOKEN ==>> ${token}")
                sharedPreference.deviceToken = token
            }
        })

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