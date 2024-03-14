package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.SubcategiesItemBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.util.SharedPreferenceUtil


class SubcategoriesAdapter(
    val context: Context,
    val data: ArrayList<SubcategoriesDetails>,
    var listener: SubcategoriesListener
) : RecyclerView.Adapter<SubcategoriesAdapter.ViewHolder>() {
    var selected = 0

    inner class ViewHolder(val binding: SubcategiesItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    /*   fun setListener(listener1: SubcategoriesListener) {
           this.listener = listener1
       }*/
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            SubcategiesItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            if (selected == position) {
                selectedView.visibility = View.VISIBLE
            } else {
                selectedView.visibility = View.GONE
            }
            if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                if (data[position].name_ar!=null) {
                    tvMakeup.text = data[position].name_ar
                }else{
                    tvMakeup.text = data[position].name
                }
            } else {
                tvMakeup.text = data[position].name.toString()
            }

            Glide.with(context).load(data[position]?.image.toString())
                .placeholder(R.drawable.header_banner).into(imgMakeup)
            mainL.setOnClickListener {
                if (selected != position) {
                    // Unselect the previously selected item
                    if (selected != 0) {
                        data[selected].isSelected = false
                    }
                }
                selected = position
                data[position].isSelected = true
                listener.onItemClick(
                    holder.absoluteAdapterPosition,
                    data?.get(position)?._id.toString()
                )
                notifyDataSetChanged()
            }
        }
    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size
    }

    interface SubcategoriesListener {
        fun onItemClick(position: Int, subcategoryId: String)
    }

}
