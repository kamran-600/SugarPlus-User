package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.ItemviewCardBinding

class CardAdapter(val context: Context, val cardList: List<String>) :
    RecyclerView.Adapter<CardAdapter.MyViewHolder>() {
    inner class MyViewHolder(val binding: ItemviewCardBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemviewCardBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
    }


    override fun getItemCount(): Int {
        return cardList.size
    }


}