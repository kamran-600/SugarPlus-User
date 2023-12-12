package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.databinding.ProductImageItemBinding

class ReviewImageAdapter(val context: Context, val list: List<String>) :
    RecyclerView.Adapter<ReviewImageAdapter.MyViewHolder>() {
    inner class MyViewHolder(val binding: ProductImageItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ProductImageItemBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            Glide.with(context).load(list[position]).into(imageView9)
        }
    }
}