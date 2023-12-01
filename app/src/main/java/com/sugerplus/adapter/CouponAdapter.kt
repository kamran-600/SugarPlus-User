package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.ItemviewProcodeBinding
import com.sugerplus.response.CouponData

class CouponAdapter(val context: Context) : RecyclerView.Adapter<CouponAdapter.MyViewHolder>() {
    val couponList = ArrayList<CouponData>()

    inner class MyViewHolder(val binding: ItemviewProcodeBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setData(listtt: ArrayList<CouponData>) {
        couponList.addAll(listtt)
        notifyItemRangeChanged(0, couponList.size)
    }

    fun clearData() {
        couponList.clear()
        notifyItemRangeChanged(0, couponList.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemviewProcodeBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            tvName.text = couponList[position].name
            tvCode.text = couponList[position].promocode
            tvDiscount.text = "Get ${couponList[position].promocode} % off"
        }
    }

    override fun getItemCount(): Int {
        return couponList.size
    }
}