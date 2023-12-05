package com.sugerplus.adapter

import android.R.attr.x
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.ItemviewProcodeBinding
import com.sugerplus.response.CouponData
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar


class CouponAdapter(val context: Context, val couponList: ArrayList<CouponData>) :
    RecyclerView.Adapter<CouponAdapter.MyViewHolder>() {
    // val couponList = ArrayList<CouponData>()
    lateinit var couponListener: CouponListener


    inner class MyViewHolder(val binding: ItemviewProcodeBinding) :
        RecyclerView.ViewHolder(binding.root)

    /* fun setData(listtt: ArrayList<CouponData>) {
         couponList.addAll(listtt)
         notifyItemRangeChanged(0, couponList.size)
     }*/

    fun setListener(lii: CouponListener) {
        couponListener = lii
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
        val formatter: DateFormat = SimpleDateFormat("dd-MMM-yyyy")
        val calendar: Calendar = Calendar.getInstance()


        holder.binding.apply {
            tvName.text = couponList[position].name
            tvCode.text = couponList[position].promocode
            tvDiscount.text = "Get ${couponList[position].promocode} % off"
            calendar.setTimeInMillis(couponList[position].end_date ?: 0)
            tvDate.text = "Valid till :${formatter.format(calendar.getTime())}"
            btnApply.setOnClickListener {
                couponListener.onApply(
                    couponList[position].discount ?: 0,
                    couponList[position].promocode ?: "",
                    couponList[position]._id ?: ""
                )
            }
        }
    }

    override fun getItemCount(): Int {
        return couponList.size
    }

    interface CouponListener {
        fun onApply(discount: Int, code: String, id: String)
    }
}