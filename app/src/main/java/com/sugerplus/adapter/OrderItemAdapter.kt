package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.OrderDetailItemLayoutBinding
import com.sugerplus.response.OrderDetails
import com.sugerplus.util.Status
import com.sugerplus.util.showToastMessage
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class OrderItemAdapter(
    val context: Context,
    val list: List<OrderDetails>,
    val listener: OrderItemListener,
    val deliver_date: Long,
    val status: Int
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

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val formatter: DateFormat = SimpleDateFormat("dd | MMM | yyyy")
        val calendar: Calendar = Calendar.getInstance()
        calendar.timeInMillis = deliver_date ?: 0
        //  holder.binding.deliveredOnDate.text = "${formatter.format(calendar.getTime())}"
        holder.binding.deliveredOnDate.text = formatDateFunction(list[position].createdAt)



        holder.binding.apply {
            tvProductName.text = list[position].name ?: ""

            tvSubTitle.text = "${list[position].subtitle ?: ""} - ${list[position].size}"

           // tvSubDiscount.text = "Discount ${list[position].discount ?: 0} %"
            if (list[position].discount!=0) {
                tvSubDiscount.text =
                    "${context.resources.getString(R.string.discount)+" "}${(list[position].discount ?: 0)} %"
            }else{
                tvSubDiscount.visibility=View.GONE
            }
            tvQuantity.text = "${context.resources.getString(R.string.quantity)}${list[position].quantity ?: 0}"
          //  tvQuantity.text = context.getString(R.string.quantity, list[position].quantity ?: 0)

            Glide.with(context).load(list[position].image ?: "").into(imageView10)
            ccOnGoingDet.setOnClickListener {
                listener.clickImage(id = list[position].product_id.toString())
            }
            if ((list[position].mrp!! > list[position].selling_price!!)) {
              //  tvSellingPrice.text = "SAR ${list[position].selling_price ?: 0}"
                //   tvMrp.text = "SAR ${list[position].mrp ?: 0}"
                tvSellingPrice.text = "${ context.resources.getString(R.string.sarr)+" "} ${(list[position].selling_price?.toFloat())}"
                tvMrp.text="${ context.resources.getString(R.string.sarr)+" "} ${(list[position].mrp?.toInt())}"
            } else {
                tvSellingPrice.text = "${ context.resources.getString(R.string.sarr)+" "} ${(list[position].selling_price?.toFloat())}"
               // tvSellingPrice.text = "SAR ${list[position].selling_price?.toFloat()}"
                tvSellingPrice.setTextColor(context.resources.getColor(R.color.black))

            }
            rateProduct.setOnClickListener {
                if (list[position]?.rating_id.toString() != "null") {
                    context.showToastMessage(context.getString(R.string.you_have_already_rated_this_product))
                } else {
                    listener.rateOrderClick(
                        list[position]._id ?: "",
                        holder.absoluteAdapterPosition,
                        orderId = list[position]?.rating_id.toString()
                    )
                    list[position].rating_id = "laxman12312"
                    notifyDataSetChanged()
                }
            }

            rateProduct.isVisible = status == Status.DELIVERED.value
            Log.e("TAG", "$status")
            when (status) {
                Status.SHIPPED.value, Status.PACKED_ORDER.value, Status.PENDING.value, Status.ACCEPTED_ADMIN.value, Status.PAYMENT_SUCCESS.value -> {
                    deliveredOnTxt.text = context.getString(R.string.expected_delivery_date)
                    deliveredOnTxt.setTextColor(context.getColor(R.color.black))
                }

                Status.DELIVERED.value -> {
                    rateProduct.text = context.getString(R.string.rate_product)
                    deliveredOnTxt.text = context.getString(R.string.onn)
                    deliveredOnTxt.setTextColor(context.getColor(R.color.darkGreen))
                }

                Status.CANCELLED.value -> {
                    deliveredOnTxt.text = context.getString(R.string.cancelled_on)
                    deliveredOnTxt.setTextColor(context.getColor(R.color.red))
                }

                Status.REJECTED_ADMIN.value -> {
                    deliveredOnTxt.text = context.getString(R.string.rejected_on)
                    deliveredOnTxt.setTextColor(context.getColor(R.color.red))
                }

                else -> {
                    deliveredOnTxt.text = context.getString(R.string.date)
                }
            }


        }

    }


    override fun getItemCount(): Int {
        return list.size
    }
    fun removeId(position: Int){
        list[position]?.rating_id="null"
    }

    interface OrderItemListener {
        fun rateOrderClick(id: String, position: Int,orderId:String)

        fun clickImage(id: String)

    }

    fun formatDateFunction(inputDate: String): String {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.getDefault())
        val outputFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
        val date: Date = inputFormat.parse(inputDate) ?: return ""
        return outputFormat.format(date)
    }
}