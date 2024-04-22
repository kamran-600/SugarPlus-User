package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.LayoutStatelistBinding
import com.sugerplus.response.stateListResponse

class stateListAdapter(var list: ArrayList<stateListResponse.Response>,val nameS:state) :
    RecyclerView.Adapter<stateListAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: LayoutStatelistBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            LayoutStatelistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            tvstateText.text = list[position].name
            cc.setOnClickListener {
                nameS.statename(list[position].name.toString())
            }
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    interface state {
        fun statename(name:String)
    }
}
