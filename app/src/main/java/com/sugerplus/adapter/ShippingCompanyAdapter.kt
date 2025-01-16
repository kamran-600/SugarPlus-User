package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.LayoutShippingBinding
import com.sugerplus.response.CartRes
import com.sugerplus.response.shippingCompanyListResponse


class ShippingCompanyAdapter(
    var mcontext:Context,
    val data: ArrayList<CartRes.shippingCompanyListResponsedata>?,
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
            rbDelivery.text= data?.get(position)?.deliveryCompanyName
            if (data?.get(position)?.price !=null) {
                tvcharge.text="${mcontext.resources.getString(R.string.shipping_charges_sar)}${(data[position].price.toString())}\n${data?.get(position)?.avgDeliveryTime}"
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
                    shippingName = data?.get(position)?.deliveryCompanyName.toString(),
                    shippingCharge = data?.get(position)?.price?.toString()?:"",
                    position=selectedPosition,
                    selectShipCompany= data!!.get(position).toShippingCompanyListResponse()
                )
            }
        }
    }
    override fun getItemCount(): Int {
        return data?.size ?: 0
    }
    interface ShippingCompany{
        fun selectShippingCompany(shippingName:String,shippingCharge:String?="",position: Int,selectShipCompany:shippingCompanyListResponse)
    }

    fun CartRes.shippingCompanyListResponsedata.toShippingCompanyListResponse() : shippingCompanyListResponse{
            return shippingCompanyListResponse(
                vendor_id = null,
                vendor_logo = this.logo,
                vendor_name = null,
                service_type = this.serviceType,
                service_name = null,
                total_charge = null,
                currency = this.currency,
                delivery_date = this.avgDeliveryTime,
                total_weight = null,
                save_amount = null,
                vat_amount = null,
                is_upon_payment = null,
                after_payment = null,
                reference = null,
                isSelected = null
            )
    }
}


