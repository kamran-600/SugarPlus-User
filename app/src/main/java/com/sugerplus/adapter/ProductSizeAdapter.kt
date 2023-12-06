package com.sugerplus.adapter

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewSizeBinding
import com.sugerplus.response.Size1

class ProductSizeAdapter(val context: Context) :
    RecyclerView.Adapter<ProductSizeAdapter.MyViewHolder>() {
    private var selectedPos = -1
    private val sizeList = ArrayList<Size1>()

    fun setData(liss: List<Size1>) {
        sizeList.clear()
        sizeList.addAll(liss)
        notifyItemRangeChanged(0, sizeList.size)
    }

    private lateinit var listenerSize: SizeClickListener

    fun setListener(lis_size: SizeClickListener) {
        listenerSize = lis_size
    }

    inner class MyViewHolder(val binding: ItemviewSizeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemviewSizeBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return sizeList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            textView20.text = sizeList[position].size
            if (selectedPos == position) {
                textView20.background = ContextCompat.getDrawable(context, R.drawable.profile_bg)
                textView20.setTextColor(Color.parseColor("#CE5476"))
            } else {
                textView20.background = ContextCompat.getDrawable(context, R.drawable.profile_bg2)
                textView20.setTextColor(Color.BLACK)

            }
            textView20.setOnClickListener {
                selectedPos = holder.absoluteAdapterPosition
                listenerSize.onSizeClick(sizeList[selectedPos].size ?: "")
                notifyDataSetChanged()
            }
        }

    }

    interface SizeClickListener {
        fun onSizeClick(size: String)
    }

}