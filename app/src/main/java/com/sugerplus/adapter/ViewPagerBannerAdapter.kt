package com.sugerplus.adapter

import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.view.PixelCopy
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.squareup.picasso.Picasso
import com.sugerplus.R
import com.sugerplus.databinding.ItemSliderBinding
import com.sugerplus.response.BannerData
import com.sugerplus.ui.product.ProductListActivity
import com.sugerplus.util.Enums


class ViewPagerBannerAdapter(
    var context: Context, var bannerList: ArrayList<BannerData>,var clickBanner:clickBanner
) : RecyclerView.Adapter<ViewPagerBannerAdapter.ViewHolder>() {
   inner class ViewHolder(val binding: ItemSliderBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =ItemSliderBinding.inflate(LayoutInflater.from(context),parent,false)
        return ViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return bannerList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            Log.e("Image", "onBindViewHolder:${bannerList} ")
            Picasso.get().load(bannerList[position].image).placeholder(R.drawable.header_banner).into(ivSlider)
            mainLayout.setOnClickListener {
/*
                context.startActivity(Intent(context,ProductListActivity::class.java)
                    .putExtra(Enums.category.toString(),bannerList[position].category)
                    .putExtra(Enums.redirected_from.toString(), Enums.banner.toString()))
*/
                clickBanner.bannner(bannerList[position].category.toString())

            }
        }
    }


}
interface clickBanner{
    fun bannner(categoryId:String)
}