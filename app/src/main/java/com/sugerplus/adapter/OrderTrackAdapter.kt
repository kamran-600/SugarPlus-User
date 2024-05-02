package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.LayoutTrackOrderBinding
import com.sugerplus.response.shipmentOrderTrackResponse
import java.text.SimpleDateFormat
import java.util.TimeZone

class OrderTrackAdapter(
    var list: ArrayList<shipmentOrderTrackResponse.Response.TrackEvents.JD014600009918363463>) :
    RecyclerView.Adapter<OrderTrackAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: LayoutTrackOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    var positionT = RecyclerView.NO_POSITION

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            LayoutTrackOrderBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            tvOrderConfirm.text = list[position].status
            tvOrderConfirmDate.text = getUtcTime2(list[position].time.toString())
            if (list[position].is_picked_up == true) {
                viewOrderConfirm.setBackgroundResource(R.drawable.selected)
                lineOrderConfirm.setBackgroundResource(R.color.darkGreen)
            } else {
                viewOrderConfirm.setBackgroundResource(R.drawable.profile_bg2)
                lineOrderConfirm.setBackgroundResource(R.color.lightGray1)
            }
            if (list.size - 1 != position) {
                lineOrderConfirm.visibility = View.VISIBLE
            } else {
                lineOrderConfirm.visibility = View.GONE
            }
        }
    }
    override fun getItemCount(): Int {
        return list.size
    }
}

fun getUtcTime2(date: String): String {
    val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss")
    inputFormat.timeZone = TimeZone.getTimeZone("UTC")
    val inputDate = inputFormat.parse(date)
    val outputFormat = SimpleDateFormat("EEEE,dd-MMM,yyyy")
    outputFormat.timeZone = TimeZone.getTimeZone("UTC")
    return outputFormat.format(inputDate)
}
