package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.TextSubcatogaryBinding
import com.sugerplus.response.SubcategoriesDetails

class SubcategoriesAdapter2(val context: Context, val list: ArrayList<SubcategoriesDetails>) :
    RecyclerView.Adapter<SubcategoriesAdapter2.MyViewHolder>() {
    var selectedPosition = 0

    inner class MyViewHolder(val binding: TextSubcatogaryBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = TextSubcatogaryBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            if (selectedPosition == position) {
                imageView2.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.pink_line
                    )
                )
            } else {
                imageView2.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.profile_container_bg
                    )
                )
            }

            mainLayout.setOnClickListener {
                selectedPosition = holder.absoluteAdapterPosition
                notifyDataSetChanged()
            }
        }

    }
}