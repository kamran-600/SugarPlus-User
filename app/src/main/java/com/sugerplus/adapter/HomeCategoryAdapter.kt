package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.LatestItemBinding
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.util.SharedPreferenceUtil

class HomeCategoryAdapter(
    val context: Context,
    val data: ArrayList<CategoriesDetails>,
    var onSelectt22: onSelectCate
) :
    RecyclerView.Adapter<HomeCategoryAdapter.ViewHolder>() {

    inner class ViewHolder(val binding: LatestItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            LatestItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            if (SharedPreferenceUtil.getInstance(context).language=="ar"){
                tvName.text = data[position].name_ar
            }else {
                tvName.text = data[position].name.toString()
            }
            Glide.with(context).load(data[position].image).placeholder(R.drawable.header_banner)
                .into(imglatestItem)

            /* data[position].image?.let {
                 Glide.with(context).load(it).placeholder(R.drawable.header_banner).into(imglatestItem)
               //  Picasso.get().load(it).placeholder(R.drawable.header_banner).into(imglatestItem)
             }*/
            bhbjk.setOnClickListener {
                onSelectt22.onClick(data[position]._id.toString(),position)
            }
        }

    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size

    }

    interface onSelectCate {
        fun onClick(id: String,position: Int)
    }

}
