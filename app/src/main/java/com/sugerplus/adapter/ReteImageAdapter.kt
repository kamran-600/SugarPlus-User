package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.databinding.ItemviewUploadimageBinding

class ReteImageAdapter(val context: Context, private val listener: ImageSelectListener) :
    RecyclerView.Adapter<ReteImageAdapter.MyViewHolder>() {
    val list = ArrayList<String>()

    inner class MyViewHolder(val binding: ItemviewUploadimageBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setData(data: String) {
        list.add(data)
        notifyItemRangeChanged(0, list.size)
    }

    fun deleteImage(position: Int) {
        list.removeAt(position - 1)
      //  notifyItemRemoved(position - 1)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ReteImageAdapter.MyViewHolder {
        return MyViewHolder(
            ItemviewUploadimageBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: ReteImageAdapter.MyViewHolder, position: Int) {
        holder.binding.apply {
            if (position == 0 && list.size == 1) {
                cardView2.visibility = View.GONE
                imgDelete.visibility = View.GONE
                uploadImage2.visibility = View.VISIBLE
            } else if (position == 0 && list.size > 1) {
                cardView2.visibility = View.GONE
                imgDelete.visibility = View.GONE
                uploadImage2.visibility = View.GONE
            } else if (position < list.size - 1) {
                cardView2.visibility = View.VISIBLE
                imgDelete.visibility = View.VISIBLE
                uploadImage2.visibility = View.GONE
            } else {
                cardView2.visibility = View.VISIBLE
                imgDelete.visibility = View.VISIBLE
                uploadImage2.visibility = View.VISIBLE
            }

            uploadImage2.setOnClickListener {
                listener.onImageSelect()
            }

            imgDelete.setOnClickListener {
                listener.onImageDelete(holder.absoluteAdapterPosition)
            }
            if (list[position].isNotEmpty())
                Glide.with(context).load(list[position]).into(imgUpload)
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

    interface ImageSelectListener {
        fun onImageSelect()


        fun onImageDelete(position: Int)
    }
}