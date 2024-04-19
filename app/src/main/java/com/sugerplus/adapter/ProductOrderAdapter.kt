package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewProductOrderBinding
import com.sugerplus.response.CartData

class ProductOrderAdapter(val context: Context) :
    RecyclerView.Adapter<ProductOrderAdapter.MyViewHolder>() {
    private val cartList = ArrayList<CartData>()

    fun setData(list: List<CartData>) {
        cartList.addAll(list)
        notifyItemRangeChanged(0, cartList.size)
    }

    fun clearData() {
        cartList.clear()
        notifyItemRangeChanged(0, cartList.size)
    }

    inner class MyViewHolder(val binding: ItemviewProductOrderBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemviewProductOrderBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            val item = cartList[position]
            val mrp = "${context.resources.getString(R.string.sarr)}${(item.quantity?.let { item.product_id?.mrp?.times(it)?.toFloat()})}"
            val selling_price ="${context.resources.getString(R.string.sarr)}${(item.quantity?.let { item.product_id?.selling_price?.times(it)?.toFloat()})}"

           // val mrp = "SAR ${item.quantity?.let { item.product_id?.mrp?.times(it) }}"
           // val selling_price = "SAR ${item.quantity?.let { item.product_id?.selling_price?.times(it) }}"
            tvProductName.text = item.product_id?.name
            tvSubTitle.text = item.product_id?.subtitle
            tvMrp.text = mrp
            tvSellingPrice.text = selling_price
           // tvSubDiscount.text = "Discount ${item.product_id?.discount} %"
            tvSubDiscount.text="${context.resources.getString(R.string.discount)}${(item.product_id?.discount)} %"
            Glide.with(context).load(item.varient_id?.image).into(imageView10)

        }

    }

    override fun getItemCount(): Int {
        return cartList.size
    }
}