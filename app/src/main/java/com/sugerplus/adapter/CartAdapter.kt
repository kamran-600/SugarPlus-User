package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewCartBinding
import com.sugerplus.response.CartData
import com.sugerplus.util.Enums

class CartAdapter(val context: Context) : RecyclerView.Adapter<CartAdapter.MyViewHolder>() {
    inner class MyViewHolder(val binding: ItemviewCartBinding) :
        RecyclerView.ViewHolder(binding.root)
    lateinit var cartListener: CartListener
    private val cartList = ArrayList<CartData>()
    fun setListener(listt: CartListener) {
        cartListener = listt
    }
    fun updateCount(position: Int, quantity: Int) {
        cartList[position].quantity = quantity
        notifyItemChanged(position)
    }
    fun setData(list: List<CartData>) {
        cartList.addAll(list)
        notifyItemRangeChanged(0, cartList.size)
    }
    fun clearData() {
        cartList.clear()
        notifyItemRangeChanged(0, cartList.size)
    }
    fun deleteItem(position: Int) {
        cartList.removeAt(position)
        notifyItemRemoved(position)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemviewCartBinding.inflate(
                LayoutInflater.from(context),
                parent,
                false))

    }
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            val item = cartList[position]
            val mrp = "${context.resources.getString(R.string.sarr)+" "}${(item.quantity?.let { item.product_id?.mrp?.times(it)?.toFloat()})}"
            val selling_price ="${context.resources.getString(R.string.sarr)+" "}${(item.quantity?.let { item.product_id?.selling_price?.times(it)?.toFloat()})}"
            tvProductName.text = item.product_id?.name
            tvSubTitle.text = item.product_id?.subtitle
            if (mrp!=selling_price) {
            }

            if ((item.product_id?.mrp!! > item.product_id.selling_price!!)) {
                tvMrp.text = mrp
                tvSellingPrice.text = selling_price

            } else {
                tvSellingPrice.text = selling_price
                tvSellingPrice.setTextColor(context.resources.getColor(R.color.black))

            }

            tvCount.text = item.quantity.toString()
            if (item.product_id.discount !=0) {
                tvSubDiscount.text =
                    "${context.resources.getString(R.string.discount) + " "}${(item.product_id?.discount)} %"
            }else{
                tvSubDiscount.visibility=View.GONE
            }
            Glide.with(context).load(item.varient_id?.image).into(imageView10)

            tvMinus.setOnClickListener {
                val selectedPos = holder.absoluteAdapterPosition
                var quantity = cartList[selectedPos].quantity ?: 0
                    quantity--
                cartListener.minusPlusClick(
                    position,
                    quantity,
                    Enums.minus.toString(),
                    cartList[selectedPos]._id ?: "")
            }

            tvPlus.setOnClickListener {
              //  Toast.makeText(context,cartList.size,Toast.LENGTH_SHORT).show()
                val selectedPos = holder.absoluteAdapterPosition
                var quantity = cartList[selectedPos].quantity ?: 0
                quantity++
                cartListener.minusPlusClick(
                    position,
                    quantity,
                    Enums.plus.toString(),
                    cartList[position]._id ?: "")
            }

            imDelete.setOnClickListener {
                val selectedPos = holder.absoluteAdapterPosition
                val id = cartList[selectedPos]._id ?: ""
                cartListener.onDeleteClick(selectedPos, id)
            }

            ccbag.setOnClickListener {
                cartListener.clickItem(item.product_id._id.toString())
            }

        }
    }

    override fun getItemCount(): Int {
        return cartList.size
    }

    fun quantity(): Int {
        return cartList.first().quantity ?: 0
    }
    fun getCartSize():Int{
        return cartList.size
    }
    interface CartListener {
        fun onDeleteClick(position: Int, cartId: String)
        fun minusPlusClick(position: Int, quantity: Int, type: String, cartId: String)
        fun clickItem(id:String)
    }
}