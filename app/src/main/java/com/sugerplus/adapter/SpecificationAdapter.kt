package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.ItemviewSpecificationBinding
import com.sugerplus.response.Specification

class SpecificationAdapter(val context:Context,val list: ArrayList<Specification>):RecyclerView.Adapter<SpecificationAdapter.MyViewHolder>() {
    inner class  MyViewHolder(val binding:ItemviewSpecificationBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemviewSpecificationBinding.inflate(LayoutInflater.from(context),parent,false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            tvTitle.text = list[position].title?:""
            tvValue.text = list[position].value?:""
        }

    }
}