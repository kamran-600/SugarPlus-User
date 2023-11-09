package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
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
        return 3
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
    }


}