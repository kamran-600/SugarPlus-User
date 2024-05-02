package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.PastOrderItemLayoutBinding
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.util.Status
import com.sugerplus.util.roundOffDecimalWithTwo
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar

class OrderPastHistoryAdapter(val context: Context) :
    RecyclerView.Adapter<OrderPastHistoryAdapter.MyViewHolder>() {

    private val orderList = ArrayList<OrderHistoryData>()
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
        val formatter: DateFormat = SimpleDateFormat("dd | MMM | yyyy")
        val calendar: Calendar = Calendar.getInstance()
        holder.binding.apply {
            val history = orderList[position]
            orderIdTxtNumber.text = "${orderList[position].order_id ?: 0L}"
           // amountNumber.text = "SAR ${orderList[position].total_amount?.roundOffDecimalWithTwo() ?: 0}"
            amountNumber.text = "${context.resources.getString(R.string.sarr)+" "}${(orderList[position].total_amount?.roundOffDecimalWithTwo() ?: 0)}"
            mainLayout122.setOnClickListener {
                pastListener.onItemClick(orderList[position])
            }

            when (history.status) {
                Status.DELIVERED.ordinal -> {
                    itemStatus.text = context.getString(R.string.completed)
                    itemDeliveredTxt.text = context.getString(R.string.completed)
                    itemStatus.setTextColor(context.getColor(R.color.darkGreen))
                    itemStatusIcon.setImageDrawable(
                        ContextCompat.getDrawable(
                            context,
                            R.drawable.completed
                        )
                    )
                    calendar.setTimeInMillis(orderList[position].manage_dates?.cancle_delivered_rejected_date ?: 0)
                    itemDeliveredDate.text = ": ${formatter.format(calendar.getTime())}"
                }

                Status.CANCELLED.ordinal -> {
                    itemStatus.text = context.getString(R.string.cancelled)
                    itemDeliveredTxt.text = context.getString(R.string.cancelled)
                    itemStatus.setTextColor(context.getColor(R.color.red))
                    downloadInvoiceBtn.visibility = View.GONE
                    itemStatusIcon.setImageDrawable(
                        ContextCompat.getDrawable(
                            context,
                            R.drawable.cancelled
                        )
                    )

                    calendar.setTimeInMillis(orderList[position].manage_dates?.cancle_delivered_rejected_date ?: 0)
                    itemDeliveredDate.text = ": ${formatter.format(calendar.getTime())}"

                }

                Status.REJECTED_ADMIN.ordinal -> {
                    itemStatus.text = context.getString(R.string.rejected)
                    itemDeliveredTxt.text = context.getString(R.string.rejected)
                    itemStatus.setTextColor(context.getColor(R.color.red))
                    downloadInvoiceBtn.visibility = View.GONE
                    itemStatusIcon.setImageDrawable(
                        ContextCompat.getDrawable(
                            context,
                            R.drawable.cancelled
                        )
                    )
                    calendar.setTimeInMillis(orderList[position].manage_dates?.cancle_delivered_rejected_date ?: 0)
                    itemDeliveredDate.text = ": ${formatter.format(calendar.getTime())}"
                }

                Status.ORDER_FAILED.ordinal -> {
                    itemStatus.text = context.getString(R.string.failed)
                    itemDeliveredTxt.text = context.getString(R.string.failed)
                    itemStatus.setTextColor(context.getColor(R.color.red))
                    downloadInvoiceBtn.visibility = View.GONE
                    itemStatusIcon.setImageDrawable(
                        ContextCompat.getDrawable(
                            context,
                            R.drawable.cancelled
                        )
                    )
                }
            }

            downloadInvoiceBtn.setOnClickListener {
                pastListener.onDownloadInvoice(history._id?:"")
            }
        }
    }

    override fun getItemCount(): Int {
        return orderList.size
    }

    interface PastListener {
        fun onItemClick(data: OrderHistoryData)
        fun onDownloadInvoice(orderId:String)
    }
}