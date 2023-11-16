package com.sugerplus.adapter

import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.ItemSliderBinding
import com.sugerplus.response.BannerResponse
import com.sugerplus.ui.product.ProductListActivity
import com.sugerplus.util.Enums


class ViewPagerBannerAdapter(
    var context: Context, var bannerList: ArrayList<BannerResponse.Response>
) : RecyclerView.Adapter<ViewPagerBannerAdapter.ViewHolder>() {
   inner class ViewHolder(val binding: ItemSliderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =ItemSliderBinding.inflate(LayoutInflater.from(context),parent,false)
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_slider, parent, false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return bannerList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            Glide.with(context).load(bannerList[position].image).into(ivSlider)
            mainLayout.setOnClickListener {
                context.startActivity(Intent(context,ProductListActivity::class.java)
                    .putExtra(Enums.category.toString(),bannerList[position].category)
                    .putExtra(Enums.banner.toString(), true))

            }
        }
    }


}