package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.ItemRecentSearchBinding
import com.sugerplus.response.RecentSearch

class RecentSearchAdapter(val context: Context,val list: ArrayList<RecentSearch>):RecyclerView.Adapter<RecentSearchAdapter.MyViewHolder>() {
    inner class MyViewHolder(val binding:ItemRecentSearchBinding):RecyclerView.ViewHolder(binding.root)
   private lateinit var listener: RecentItemClickListener
    fun setListener(lis :RecentItemClickListener){
        listener=lis
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemRecentSearchBinding.inflate(LayoutInflater.from(context),parent,false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size

    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            tvName.text = list[position].text
            mainLayout.setOnClickListener {
                listener.onItemClick(list[holder.absoluteAdapterPosition].text?:"")
            }
            imgDelete.setOnClickListener {
                listener.onItemDelete(holder.absoluteAdapterPosition,list[position]._id?:"")
            }
        }
    }

    interface RecentItemClickListener{
        fun onItemClick(text: String)
        fun onItemDelete(position: Int,id:String)
    }
}