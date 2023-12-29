package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.FaqItemBinding
import com.sugerplus.databinding.ItemNotificationBinding
import com.sugerplus.response.FaqResponse
import com.sugerplus.response.NotificationListResponse
import com.sugerplus.util.getUtcTime2
import java.text.SimpleDateFormat
import java.util.TimeZone

class NotificationAdapter(var list:ArrayList<NotificationListResponse.Response.Notification>?,var readNotification:Readmessage) : RecyclerView.Adapter<NotificationAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: ItemNotificationBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemNotificationBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemView.apply {
            if (list != null) {
                holder.binding.tvNotificationName.text =list?.get(position)?.notification?.title
                holder.binding.tvdesc.text = list?.get(position)?.notification?.description
                holder.binding.tvdatenotification.text =list?.get(position)?.createdAt
                 //   getUtcTime2(list?.get(position)?.createdAt.toString())
            }
            holder.binding.ccmain.setOnClickListener {
               readNotification.readNotification(id = list?.get(position)?._id.toString())
                list?.get(position)?.is_read = if (list?.get(position)?.is_read == 1) 0 else 1
            }
            if (list?.get(position)?.is_read== 1) {
                holder.binding.vSelect.visibility=View.GONE
                holder.binding.ccmain.setBackgroundDrawable(resources.getDrawable(R.drawable.bg_notification_unselected))
            } else {
                holder.binding.vSelect.visibility=View.VISIBLE
                holder.binding.ccmain.setBackgroundDrawable(resources.getDrawable(R.drawable.bg_notification_select))
            }
        }
    }
    override fun getItemCount(): Int {
        return list?.size?:0
    }
    interface  Readmessage{
        fun readNotification(id:String)
    }


}
