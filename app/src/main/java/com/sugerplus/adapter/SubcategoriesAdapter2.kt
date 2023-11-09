package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.TextSubcatogaryBinding
import com.sugerplus.response.SubcategoriesDetails

class SubcategoriesAdapter2(
    val context: Context,
    val list: ArrayList<SubcategoriesDetails>,
    var subCatId: String
) :
    RecyclerView.Adapter<SubcategoriesAdapter2.MyViewHolder>() {
    private var selectedPosition = -1
    private lateinit var listener11: ItemClickListener

    inner class MyViewHolder(val binding: TextSubcatogaryBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(listtt: ItemClickListener) {
        listener11 = listtt
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = TextSubcatogaryBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {

        holder.binding.apply {
            if (subCatId.isNotEmpty() && subCatId == list[position]._id) {
                selectedPosition = holder.absoluteAdapterPosition
                imageView2.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.pink_line
                    )
                )
                subCatId = "heugugffdf"
            }
            textView.text = list[position].name ?: ""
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
                list[position]._id?.let { it1 -> listener11.onItemClick(it1) }
                notifyDataSetChanged()
            }
        }

    }

    interface ItemClickListener {
        fun onItemClick(subCatId: String)

    }
}