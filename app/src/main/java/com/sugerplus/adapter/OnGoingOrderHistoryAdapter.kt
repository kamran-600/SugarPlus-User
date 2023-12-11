package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.OnGoingOrderItemLayoutBinding
import com.sugerplus.response.OrderHistoryData

class OnGoingOrderHistoryAdapter(val context: Context) :
    RecyclerView.Adapter<OnGoingOrderHistoryAdapter.MyViewHolder>() {
    val list = ArrayList<OrderHistoryData>()
    lateinit var orderHistoryListener: OrderHistoryListener

    inner class MyViewHolder(val binding: OnGoingOrderItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setData(litt: List<OrderHistoryData>) {
        list.addAll(litt)
        notifyItemChanged(0, list.size)

    }

    fun setListener(liite: OrderHistoryListener) {
        orderHistoryListener = liite
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): OnGoingOrderHistoryAdapter.MyViewHolder {
        return MyViewHolder(
            OnGoingOrderItemLayoutBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: OnGoingOrderHistoryAdapter.MyViewHolder, position: Int) {
        holder.binding.apply {
            val history = list[position]
            orderIdTxtNumber.text = "#${history.order_id}"
            deliveryDateNumber.text = "12/jun/2023"
            paymentMethodNumber.text = history.payment_method
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    interface OrderHistoryListener {
        fun onCancelClick(orderId:String)
        fun onDetails(data:OrderHistoryData)
        fun onDownLoad()
    }

}