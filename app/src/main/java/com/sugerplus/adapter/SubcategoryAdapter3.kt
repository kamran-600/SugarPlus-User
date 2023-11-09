package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.TextSubcategory2Binding
import com.sugerplus.response.SubcategoriesDetails

class SubcategoryAdapter3(val context: Context, val lis: ArrayList<SubcategoriesDetails>) :
    RecyclerView.Adapter<SubcategoryAdapter3.MyViewHolder>() {
    private var selectedPosition = -1
    lateinit var listenerewee: ItemClickListener

    inner class MyViewHolder(val binding: TextSubcategory2Binding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(liee: ItemClickListener) {
        listenerewee = liee
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): SubcategoryAdapter3.MyViewHolder {
        val binding = TextSubcategory2Binding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SubcategoryAdapter3.MyViewHolder, position: Int) {
        holder.binding.apply {
            subCat.text = lis[position].name ?: ""
            subCat.isChecked = selectedPosition == position
            mainLayout.setOnClickListener {
                selectedPosition = holder.absoluteAdapterPosition
                lis[position]._id?.let { it1 -> listenerewee.onItemClick(it1) }
                notifyDataSetChanged()
            }
        }


    }

    override fun getItemCount(): Int {
        return lis.size
    }

    interface ItemClickListener {
        fun onItemClick(id: String)
    }
}