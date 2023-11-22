package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.core.content.contentValuesOf
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.RecomendationItemBinding
import com.sugerplus.response.ProductDetails
import com.sugerplus.ui.product.ProductDetailsActivity
import com.sugerplus.util.Enums
import kotlin.reflect.typeOf


class RecommendationsItemAdapter(val context: Context, val list: ArrayList<ProductDetails>,val type:String) :
    RecyclerView.Adapter<RecommendationsItemAdapter.ViewHolder>() {
    private lateinit var listener22: ProductItemClickListener


    inner class ViewHolder(val binding: RecomendationItemBinding) :
        RecyclerView.ViewHolder(binding.root)



    fun setListener(list: ProductItemClickListener) {
        listener22 = list

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            RecomendationItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }


    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        Log.e("TAG", "onBindViewHolder: ${list.size}")

        holder.binding.apply {
            Glide.with(context).load(list[position].title_image).into(imglatestItem)
            tvProductname.text = list[position].name ?: ""
            tvpriceFour.text = "$${list[position].mrp.toString()}"
            tvSelingPrice.text = "$${list[position].selling_price.toString()}"
            tvLorem.text = list[position].subtitle
            mainLayout.setOnClickListener {
                list[position]._id?.let { it1 ->
                  listener22.onProductItemClick(it1)
                }
            }

            favorite.setOnClickListener{
                list[position]._id?.let {
                        it1 -> listener22.onFavoriteClick(it1)
                }
            }

            if (type ==Enums.favorites.toString()){
               favorite.setImageDrawable(ContextCompat.getDrawable(context,R.drawable.ic_delete))
            }else{
               if (list[position].is_favourite == true) {
                   favorite.setImageDrawable(ContextCompat.getDrawable(context,R.drawable.ic_heart_favorites_on))
               }else{
                   favorite.setImageDrawable(ContextCompat.getDrawable(context,R.drawable.ic_heart_off))
               }
            }

        }


    }

    override fun getItemCount(): Int {
        return list.size
    }

    interface ProductItemClickListener {
        fun onProductItemClick(id: String)
        fun onFavoriteClick(id:String)
    }

}
