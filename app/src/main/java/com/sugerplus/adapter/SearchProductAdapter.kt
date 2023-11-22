package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.databinding.ItemProductSearchBinding
import com.sugerplus.response.ProductDetails

class SearchProductAdapter(val context:Context, val list: ArrayList<ProductDetails>):RecyclerView.Adapter<SearchProductAdapter.MyViewHolder>() {
    inner class MyViewHolder (val binding:ItemProductSearchBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding =ItemProductSearchBinding.inflate(LayoutInflater.from(context),parent,false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            tvName.text = list[position].name
            Glide.with(context).load(list[position].title_image).into(image)
        }

    }
}