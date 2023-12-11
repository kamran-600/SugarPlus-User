package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.ItemviewReviewBinding

class ReviewAdapter(val context: Context, val reviewList: List<String>) :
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

    override fun getItemCount(): Int {
        return reviewList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
    }

}