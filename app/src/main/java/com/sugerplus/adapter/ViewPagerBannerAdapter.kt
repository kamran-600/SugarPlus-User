package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.response.BannerResponse


class ViewPagerBannerAdapter(
    var context: Context, var bannerList: ArrayList<BannerResponse.Response>
) : RecyclerView.Adapter<ViewPagerBannerAdapter.ViewHolder>() {
    class ViewHolder(view: View) : RecyclerView.ViewHolder(view)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_slider, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int {
        return bannerList.size
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemView.apply {
            val mBannerImage = findViewById<ImageView>(R.id.ivSlider)
            Glide.with(this).load(bannerList[position].image).into(mBannerImage)
           // Glide.with(this).load(bannerList[position].image?.get(0)).into(mBannerImage)
/*
            setOnClickListener {
                it.context.startActivity(
                    Intent(it.context, WebViewActivity::class.java)
                        .putExtra("url", bannerList[position].link.toString())
                )
            }
*/
        }
    }


}