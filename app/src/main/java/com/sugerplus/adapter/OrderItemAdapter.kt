package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.OrderDetailItemLayoutBinding
import com.sugerplus.response.OrderDetails

class OrderItemAdapter(val context: Context, val list: List<OrderDetails>) :
    RecyclerView.Adapter<OrderItemAdapter.MyViewHolder>() {

    inner class MyViewHolder(val binding: OrderDetailItemLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            OrderDetailItemLayoutBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {

        }
    }

    override fun getItemCount(): Int {

        return list.size
    }
}