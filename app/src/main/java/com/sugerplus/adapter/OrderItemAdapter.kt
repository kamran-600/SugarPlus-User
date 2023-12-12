package com.sugerplus.adapter

import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.databinding.OrderDetailItemLayoutBinding
import com.sugerplus.response.OrderDetails
import com.sugerplus.util.Enums
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar

class OrderItemAdapter(
    val context: Context,
    val list: List<OrderDetails>,
    val listener: OrderItemListener,
    val redirected_from: String
) :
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
        val formatter: DateFormat = SimpleDateFormat("dd | MM | yyyy")
        val calendar: Calendar = Calendar.getInstance()
        holder.binding.apply {
            rateProduct.isVisible = redirected_from == Enums.past.toString()
            tvProductName.text = list[position].name ?: ""
            tvSubTitle.text = list[position].subtitle ?: ""
            calendar.setTimeInMillis(list[position].delivery_date ?: 0)
            deliveredOnDate.text = "${formatter.format(calendar.getTime())}"
            tvSubDiscount.text = "Discount ${list[position].discount ?: 0} %"
            tvQuantity.text = "Quantity- ${list[position].quantity ?: 0}"
            tvSellingPrice.text = "$${list[position].selling_price ?: 0}"
            tvMrp.text = "$${list[position].mrp ?: 0}"
            Glide.with(context).load(list[position].title_image ?: "").into(imageView10)
            rateProduct.setOnClickListener {
                listener.rateOrderClick(list[position]._id ?: "")
            }
        }


    }

    override fun getItemCount(): Int {
        return list.size
    }

    interface OrderItemListener {
        fun rateOrderClick(id: String)
    }
}