package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.LatestItemBinding
import com.sugerplus.response.CategoryListResponse


class LatestItemAdapter(val context: Context, val data: ArrayList<CategoryListResponse.Response>,var onSelectt:onSelect) :
    RecyclerView.Adapter<LatestItemAdapter.ViewHolder>() {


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
            tvName.text = data[position]!!.name.toString()
            Glide.with(context).load(data[position]?.image.toString())
                .placeholder(R.drawable.header_banner).into(imglatestItem)
            bhbjk.setOnClickListener {
                onSelectt.onClick(data[position]._id.toString())

            }



        }


    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size

    }

    interface onSelect {
fun onClick(id:String)

    }

}
