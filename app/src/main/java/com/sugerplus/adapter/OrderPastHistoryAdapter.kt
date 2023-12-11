package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.PastOrderItemLayoutBinding
import com.sugerplus.response.OrderHistoryData

class OrderPastHistoryAdapter(val context: Context) :
    RecyclerView.Adapter<OrderPastHistoryAdapter.MyViewHolder>() {

    val orderList = ArrayList<OrderHistoryData>()
    lateinit var pastListener: PastListener


    inner class MyViewHolder(val binding: PastOrderItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setData(listt12: List<OrderHistoryData>) {
        orderList.addAll(listt12)
        notifyItemChanged(0, orderList.size)
    }

    fun setListener(liitete: PastListener) {
        pastListener = liitete
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyViewHolder {
        return MyViewHolder(
            PastOrderItemLayoutBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: OrderPastHistoryAdapter.MyViewHolder, position: Int) {
        holder.binding.apply {
        }
    }

    override fun getItemCount(): Int {
        return orderList.size
    }

    interface PastListener {
        fun onItemClick()
        fun onDownloadInvoice()
    }
}