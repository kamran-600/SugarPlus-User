package com.sugerplus.adapter

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewShadeColorBinding
import com.sugerplus.response.Varient


class ProductVariantAdapter(val context: Context) :
    RecyclerView.Adapter<ProductVariantAdapter.MyViewHolder>() {
    var isSelectedItem = -1
    val variantList = ArrayList<Varient>()
    lateinit var variantListener: VariantListener

    inner class MyViewHolder(val binding: ItemviewShadeColorBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(listener2323: VariantListener) {
        variantListener = listener2323

    }

    fun setData(listtt: List<Varient>) {
        variantList.addAll(listtt)
        notifyItemRangeChanged(0, variantList.size)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemviewShadeColorBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return variantList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            if (variantList[position].color?.length != 0) {
                if (variantList[position].color?.length!! < 8) {
                    viewVariant.setBackgroundColor(Color.parseColor(variantList[position].color))
                }
            }
            if (isSelectedItem == -1) {
                if (position == 0) {
                    checkedImg.visibility = View.VISIBLE
                } else {
                    checkedImg.visibility = View.GONE
                }
            } else {
                if (isSelectedItem == position) {
                    checkedImg.visibility = View.VISIBLE
                } else {
                    checkedImg.visibility = View.GONE
                }
            }
            mainLayout.setOnClickListener {
                if (variantList[position].color?.length != 0) {
                    isSelectedItem = holder.absoluteAdapterPosition
                    variantListener.onVariantClick(variantList[isSelectedItem], isSelectedItem)
                    notifyDataSetChanged()
                }
            }


        }
    }

    interface VariantListener {
        fun onVariantClick(variant: Varient, position: Int)
    }
}

