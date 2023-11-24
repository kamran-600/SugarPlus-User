package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.CategoryItemBinding
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.response.SubcategoriesDetails


class CategoriesAdapter(
    val context: Context,
    val data: ArrayList<SubcategoriesDetails>,
    var selectCat: selectCat
) : RecyclerView.Adapter<CategoriesAdapter.ViewHolder>() {

    var selected = -1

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

            if (selected == -1) {

                if (data[position].isSelected == true) {
                    selectedView.isVisible = true
                } else if (data.filter { it.isSelected == true }.isNullOrEmpty()) {
                    if (position == 0)
                        selectedView.isVisible = true
                }
            } else
                selectedView.isVisible = position == selected
            mainl.setOnClickListener {
                selected = position
                data[position].isSelected = true

                selectCat.onSelectCat(data[position]._id.toString())

                notifyDataSetChanged()
            }
            tvMakeup.text = data[position]!!.name.toString()
            Glide.with(context).load(data[position]?.image.toString())
                .placeholder(R.drawable.header_banner).into(imgMakeup)

        }


    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return data.size
    }

}

interface selectCat {
    fun onSelectCat(id: String)
}

