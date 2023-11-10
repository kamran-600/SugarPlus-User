package com.sugerplus.adapter

import android.content.Context
import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewShadeColorBinding


class ShadeColorAdapter(val context: Context) :
    RecyclerView.Adapter<ShadeColorAdapter.MyViewHolder>() {
    inner class MyViewHolder(val binding: ItemviewShadeColorBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemviewShadeColorBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return 1
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        val drawable = ContextCompat.getDrawable(context,R.drawable.circle_color)
        holder.binding.apply {


        }
    }


}