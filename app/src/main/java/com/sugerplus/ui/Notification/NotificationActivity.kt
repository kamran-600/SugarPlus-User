package com.sugerplus.ui.Notification

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.sugerplus.R
import com.sugerplus.adapter.NotificationAdapter
import com.sugerplus.databinding.ActivityNotificationBinding
import com.sugerplus.response.NotificationListResponse
import com.sugerplus.util.ErrorUtil
import com.sugerplus.util.SharedPreferenceUtil
import com.sugerplus.util.setStatusBarTransparentNew
import com.sugerplus.viewmodel.M7ViewModel

class NotificationActivity : AppCompatActivity(), View.OnClickListener {
    lateinit var binding: ActivityNotificationBinding
    private lateinit var viewModel: M7ViewModel
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotificationBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setStatusBarTransparentNew()
        initView()
        observer()
    }
    private fun initView() {
        if (SharedPreferenceUtil.getInstance(this).language=="ar"){
            binding.tvback.setCompoundDrawablesWithIntrinsicBounds(null,null,resources.getDrawable(
                R.drawable.pink_arrow),null)
        }
        binding.ccNoty.setOnClickListener {
            binding.ccMarkAllRead.visibility = View.GONE
        }
        binding.tvback.setOnClickListener { onBackPressed() }
        binding.ivdots.setOnClickListener(this)
        binding.tvallMark.setOnClickListener(this)
        binding.tvClearAll.setOnClickListener(this)
        viewModel = ViewModelProvider(this)[M7ViewModel::class.java]
        viewModel.notificationList(access_token = SharedPreferenceUtil.getInstance(this).accessToken,
            language =SharedPreferenceUtil.getInstance(this).language
        )
    }
    private fun observer() {
        viewModel.responseNotificationList.observe(this) {
         it.response?.notification_list?.reverse()
            binding.rvNotification.adapter =
                NotificationAdapter( it.response?.notification_list, object : NotificationAdapter.Readmessage {
                    override fun readNotification(id: String) {
                        binding.ccMarkAllRead.visibility = View.GONE
                        viewModel.readMark(
                            access_token = SharedPreferenceUtil.getInstance(this@NotificationActivity).accessToken,
                            SharedPreferenceUtil.getInstance(this@NotificationActivity).language,
                            id = id
                        )
                    }
                })
        }
        /*.................READ UnREAD OBSERVER.................................*/
        viewModel.responseReadMark.observe(this) {
            viewModel.notificationList(access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                language =SharedPreferenceUtil.getInstance(this).language)
        }
        /*.....................Mark All Read...........................................................*/
        viewModel.responseMarkAllRead.observe(this) {
            viewModel.notificationList(access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                language =SharedPreferenceUtil.getInstance(this).language)
            binding.ccMarkAllRead.visibility = View.GONE
           // binding.rvNotification.adapter?.notifyDataSetChanged()
        }
        /*.............Clear all notification...............................................................*/
        viewModel.responseClearAllNotification.observe(this){
            binding.ccMarkAllRead.visibility = View.GONE
            viewModel.notificationList(access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                language =SharedPreferenceUtil.getInstance(this).language)
        }
        viewModel.progress.observe(this) {
            if (it) {
                binding.progressbar.visibility = View.VISIBLE
            } else {
                binding.progressbar.visibility = View.GONE
            }
        }
        viewModel.error.observe(this) {
            ErrorUtil.handlerGeneralError(this, it)
        }
    }

    override fun onClick(p0: View?) {
        when (p0?.id) {
            R.id.ivdots -> {
                if ( binding.ccMarkAllRead.visibility==View.VISIBLE){
                    binding.ccMarkAllRead.visibility = View.GONE
                }else
                binding.ccMarkAllRead.visibility = View.VISIBLE
            }
            R.id.tvallMark -> {
                viewModel.markAllReadNotification(
                    access_token = SharedPreferenceUtil.getInstance(
                        this
                    ).accessToken,
                    SharedPreferenceUtil.getInstance(this).language
                )
            }
            R.id.tvClearAll -> {
                viewModel.clearAllNotification(access_token = SharedPreferenceUtil.getInstance(this).accessToken,
                    SharedPreferenceUtil.getInstance(this).language)
            }
        }
    }
}