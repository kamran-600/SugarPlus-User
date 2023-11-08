package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.SubcategiesItemBinding
import com.sugerplus.response.SubcategoriesDetails


class SubcategoriesAdapter(
    val context: Context,
    val data: ArrayList<SubcategoriesDetails>
) : RecyclerView.Adapter<SubcategoriesAdapter.ViewHolder>() {
    private lateinit var listener: SubcategoriesListener


    inner class ViewHolder(val binding: SubcategiesItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(listener1: SubcategoriesListener) {
        this.listener = listener1

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            SubcategiesItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.apply {
            tvMakeup.text = data[position].name.toString()
            Glide.with(context).load(data[position]?.image.toString())
                .placeholder(R.drawable.header_banner).into(imgMakeup)
            mainL.setOnClickListener { listener.onItemClick(holder.absoluteAdapterPosition) }
        }


    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size
    }

    interface SubcategoriesListener {
        fun onItemClick(position: Int)
    }

}
