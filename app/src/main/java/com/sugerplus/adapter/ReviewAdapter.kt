package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewReviewBinding
import com.sugerplus.response.ReviewData
import com.sugerplus.util.CommonUtils
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Calendar

class ReviewAdapter(private val context: Context, private val reviewList: List<ReviewData>) :
    RecyclerView.Adapter<ReviewAdapter.MyViewHolder>() {
    inner class MyViewHolder(val binding: ItemviewReviewBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemviewReviewBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }


    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val formatter: DateFormat = SimpleDateFormat("dd/MMM/yyyy")
        val calendar: Calendar = Calendar.getInstance()

        holder.binding.apply {
            //calendar.setTimeInMillis(reviewList[position].expected_delivery_date ?: 0)
            // tvDate.text = "${ formatter.format(calendar.getTime()) }"
            Glide.with(context).load(reviewList[position].user?.profile_image)
                .placeholder(R.drawable.user).into(imgUser)
            val fullName =
                "${reviewList[position].user?.first_name} ${reviewList[position].user?.last_name}"
            tvUser.text = fullName
            ratingBar.rating = reviewList[position].rating ?: 0f
            textView42.text = reviewList[position].review.toString()
            tvDate.text = CommonUtils.reviewDate(reviewList[position].createdAt ?: "12T12")

            reviewList[position].images?.let {
                val adapter = ReviewImageAdapter(
                    context,
                    it
                )
                recyclerView.adapter = adapter
                adapter.notifyItemRangeChanged(0, it.size)
            }


        }
    }

    override fun getItemCount(): Int {
        return reviewList.size
    }


}