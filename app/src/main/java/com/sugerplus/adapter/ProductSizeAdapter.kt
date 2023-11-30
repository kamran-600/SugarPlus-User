package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewSizeBinding
import com.sugerplus.response.Size1

class ProductSizeAdapter(val context: Context, val list: List<Size1>) :
    RecyclerView.Adapter<ProductSizeAdapter.MyViewHolder>() {
    private var selectedPos = 0

    private lateinit var listenerSize: SizeClickListener

    fun setListener(lis_size:SizeClickListener){
       listenerSize = lis_size
    }

    inner class MyViewHolder(val binding: ItemviewSizeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemviewSizeBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            textView20.text = list[position].size
            if (selectedPos == position) {
                textView20.background = ContextCompat.getDrawable(context, R.drawable.profile_bg)
            } else {
                textView20.background = ContextCompat.getDrawable(context, R.drawable.profile_bg2)

            }
            textView20.setOnClickListener {
                selectedPos = holder.absoluteAdapterPosition
                listenerSize.onSizeClick(list[selectedPos].size?:"")
                notifyDataSetChanged()
            }
        }

    }

    interface SizeClickListener {
        fun onSizeClick(size: String)
    }

}