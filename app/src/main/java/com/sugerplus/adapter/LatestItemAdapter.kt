package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso
import com.sugerplus.R
import com.sugerplus.databinding.LatestItemBinding
import com.sugerplus.response.ProductDetails
import com.sugerplus.util.SharedPreferenceUtil


class LatestItemAdapter(val context: Context, val data: ArrayList<ProductDetails>,var onSelectt:onSelect) :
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
            if (SharedPreferenceUtil.getInstance(context).language=="ar"){
                tvName.text = data[position].name_ar
            }else {
                tvName.text = data[position].name.toString()
            }
            data[position].title_image?.let {
                Picasso.get().load(it).placeholder(R.drawable.header_banner).into(imglatestItem)
            }
            bhbjk.setOnClickListener {
                onSelectt.onClick(data[position]._id.toString())

            }
            if (data[position].is_available == true) {
                tvUnavailable.visibility = View.INVISIBLE
            }else{
                tvUnavailable.visibility = View.VISIBLE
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
