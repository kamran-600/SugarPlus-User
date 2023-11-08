package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.databinding.RecomendationItemBinding
import com.sugerplus.response.ProductDetails


class RecommendationsItemAdapter(val list: ArrayList<ProductDetails>) : RecyclerView.Adapter<RecommendationsItemAdapter.ViewHolder>() {


    inner class ViewHolder(val binding: RecomendationItemBinding) :
        RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            RecomendationItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Log.e("TAG", "onBindViewHolder: ${list.size}")


    }

    // return the size of languageList
    override fun getItemCount(): Int {
        return list.size
    }

}
