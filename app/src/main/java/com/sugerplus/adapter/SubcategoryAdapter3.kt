package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.TextSubcategory2Binding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.categoryListRespnse
import com.sugerplus.response.subsubCategoryResponse


class SubcategoryAdapter3(val context: Context, val lis: ArrayList<categoryListRespnse.Response>) :
    RecyclerView.Adapter<SubcategoryAdapter3.MyViewHolder>() {
    var selectedPosition = -1
    var previousPosition = -1
    lateinit var listenerewee: ItemClickListener

    inner class MyViewHolder(val binding: TextSubcategory2Binding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(liee: ItemClickListener) {
        listenerewee = liee
    }

    fun clearSelectedItem(selectedPosition: Int) {
        this.selectedPosition = selectedPosition
        lis[selectedPosition].isSelected = false
        notifyItemChanged(selectedPosition)


    }

    fun clearItemSelection() {
        lis.forEach {
            it.isSelected = false
        }
        notifyItemRangeChanged(0, lis.size)
    }

    fun updatePrivousPos(position: Int) {
        previousPosition = position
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
            /* if (position ==0){
                 mainLayout.visibility =View.GONE
             } else  mainLayout.visibility =View.VISIBLE*/

            if (lis[position].isSelected == true) {
                checked.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.radio_btn_active
                    )
                )
                previousPosition = position
            } else {
                checked.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.radio_btn_inactive
                    )
                )
            }

            subCat.text = lis[position].name ?: ""
            mainLayout.setOnClickListener {
                selectedPosition = holder.absoluteAdapterPosition
                if (previousPosition == -1) {
                    previousPosition = selectedPosition
                } else {
                    lis[previousPosition].isSelected = false
                    notifyItemChanged(previousPosition)
                    previousPosition = selectedPosition
                }
                lis[position].isSelected = true
                notifyItemChanged(selectedPosition)
                lis[position]._id?.let { it1 ->
                    listenerewee.onItemClick(
                        it1,
                        holder.absoluteAdapterPosition
                    )
                }
            }
        }


    }

    fun previousPosition(): Int {
        return selectedPosition
    }

    override fun getItemCount(): Int {
        return lis.size
    }

    interface ItemClickListener {
        fun onItemClick(id: String, selectedPosition: Int)
    }
}