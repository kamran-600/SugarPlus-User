package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.CategoryItemBinding
import com.sugerplus.databinding.SubSubCategoryLayoutBinding
import com.sugerplus.databinding.SubcategiesItemBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.subsubCategoryResponse
import com.sugerplus.util.SharedPreferenceUtil


class SubSubCategoriesAdapter(
    var context: Context,
    val data: ArrayList<subsubCategoryResponse.Response>,
    var subsubitem:subsubCategory
) : RecyclerView.Adapter<SubSubCategoriesAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: SubSubCategoryLayoutBinding) :
        RecyclerView.ViewHolder(binding.root)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            SubSubCategoryLayoutBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }
    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            Glide.with(context).load(data[position]?.image.toString())
                .placeholder(R.drawable.header_banner).into(imgMakeup)
            if (SharedPreferenceUtil.getInstance(context).language=="ar"){
                if (data[position].name_ar!=null) {
                    tvMakeup.text = data[position].name_ar
                }else{
                    tvMakeup.text = data[position].name
                }
            }else {
                tvMakeup.text = data[position].name
            }
            mainl.setOnClickListener {
                subsubitem.subsubCategoryItem(id = data[position]._id?.toString()?:""
                )
            }
        }
    }
    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size
    }
    interface subsubCategory{
        fun subsubCategoryItem(id:String)
    }
}


