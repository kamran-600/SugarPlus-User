package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.content.SharedPreferences
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.google.android.gms.common.util.SharedPreferencesUtils
import com.sugerplus.R
import com.sugerplus.databinding.CategoryItemBinding
import com.sugerplus.databinding.LayoutShippingBinding
import com.sugerplus.databinding.SubSubCategoryLayoutBinding
import com.sugerplus.databinding.SubcategiesItemBinding
import com.sugerplus.response.BaseReponse2
import com.sugerplus.response.CartRes
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.shippingCompanyListResponse
import com.sugerplus.response.subsubCategoryResponse
import com.sugerplus.util.SharedPreferenceUtil


class ShippingCompanyAdapter(
    var mcontext:Context,
    val data: ArrayList<shippingCompanyListResponse>,
    private val shippingAddres:ShippingCompany
) : RecyclerView.Adapter<ShippingCompanyAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: LayoutShippingBinding) :
        RecyclerView.ViewHolder(binding.root)
    private var selectedPosition = RecyclerView.NO_POSITION
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            LayoutShippingBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }
    @SuppressLint("ResourceAsColor", "SetTextI18n")
    override fun onBindViewHolder(holder: ViewHolder, @SuppressLint("RecyclerView") position: Int) {
        holder.binding.apply {
            rbDelivery.isChecked = position == selectedPosition
            rbDelivery.text= data[position].vendor_name.toString()
            if (data[position].total_charge!=null) {
                tvcharge.text="${mcontext.resources.getString(R.string.shipping_charges_sar)}${(data[position].total_charge.toString())}"
               // tvcharge.text = Context.getString(R.string.shipping_charges_sar) + data[position].total_charge.toString()
            }else{
                tvcharge.text ="${mcontext.resources.getString(R.string.shipping_charges_sar)}${+0}"
            }
            rbDelivery.setOnClickListener {
                if (position != selectedPosition) {
                    selectedPosition = position
                    notifyDataSetChanged()
                }
                shippingAddres.selectShippingCompany(
                    shippingName = data[position].vendor_name.toString(),
                    shippingCharge = data[position].total_charge?.toString()?:"",
                    position=selectedPosition,
                    selectShipCompany=data[position])
            }
        }
    }
    override fun getItemCount(): Int {
        return data.size
    }
    interface ShippingCompany{
        fun selectShippingCompany(shippingName:String,shippingCharge:String?="",position: Int,selectShipCompany:shippingCompanyListResponse)
    }
}


