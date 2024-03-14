package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.CategoryItemBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.util.SharedPreferenceUtil

class CategoriesAdapter(
    val context: Context,
    val data: ArrayList<SubcategoriesDetails>,
    var selectCat: selectCat,
    var selected: Int = 0
) : RecyclerView.Adapter<CategoriesAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: CategoryItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            CategoryItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            if (selected == position) {
                imgMakeup.setBackgroundResource(R.drawable.subcategories_bg)
            } else {
                imgMakeup.setBackgroundResource(R.drawable.category_unselected_bg)
            }
            mainl.setOnClickListener {
                if (selected != position) {
                    if (selected != 0) {
                        data[selected].isSelected = false
                    }
                }
                selected = position
                data[position].isSelected = true
                selectCat.onSelectCat(data[position]._id.toString(), position)
                notifyDataSetChanged()
            }
            if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                tvMakeup.text = data[position].name_ar.toString()
            } else {
                tvMakeup.text = data[position].name.toString()
            }
            Glide.with(context).load(data[position].image.toString())
                .placeholder(R.drawable.header_banner).into(imgMakeup)
        }
    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size
    }


}


interface selectCat {
    fun onSelectCat(id: String, position: Int)
}

