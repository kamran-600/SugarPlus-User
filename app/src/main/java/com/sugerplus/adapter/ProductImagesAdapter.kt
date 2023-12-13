package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.ProductImageItemBinding

class ProductImagesAdapter(val context: Context, val list: List<String>) :
    RecyclerView.Adapter<ProductImagesAdapter.MyViewHolder>() {
    private var selectedPosition = 0
    private lateinit var listenerrrr: ImageClickListener

    inner class MyViewHolder(val binding: ProductImageItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(ltt: ImageClickListener) {
        listenerrrr = ltt
    }

    fun updateSelectedPosition(po: Int) {
        selectedPosition = po
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ProductImageItemBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            if (selectedPosition == position) {
                mainLayout.background = ContextCompat.getDrawable(context, R.drawable.rec_8rbw)
            } else {
                mainLayout.background = ContextCompat.getDrawable(context, R.drawable.rec_8rb)
            }

            Glide.with(context).load(list[position]).into(imageView9)

            mainLayout.setOnClickListener {
                selectedPosition = holder.bindingAdapterPosition
                listenerrrr.onItemClickListener(list[position])
                notifyDataSetChanged()
            }
        }

    }

    interface ImageClickListener {
        fun onItemClickListener(image: String)
    }

}