package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.ItemviewAddressBinding
import com.sugerplus.response.AddressData
import com.sugerplus.util.Enums

class AddressListAdapter(val context: Context) :
    RecyclerView.Adapter<AddressListAdapter.MyViewHolder>() {
    private val addressList = ArrayList<AddressData>()
    lateinit var addressListener: AddressListener
    private var selectedPosition = -1
    private var previousPosition = -1
    private var redirected_from = ""

    inner class MyViewHolder(val binding: ItemviewAddressBinding) :
        RecyclerView.ViewHolder(binding.root)

    fun setListener(listtte: AddressListener) {
        addressListener = listtte
    }

    fun setRedirectedFrom(redirected: String) {
        redirected_from = redirected
    }

    fun setData(list: ArrayList<AddressData>) {
        addressList.addAll(list)
        notifyItemRangeChanged(0, addressList.size)
    }

    fun deleteItem(position: Int) {
        addressList.removeAt(position)
        notifyItemRemoved(position)
    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = ItemviewAddressBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        return addressList.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            val address = addressList[position]
            val completeAddress =
                "${address.address},${address.locality}, ${address.city},${address.state},(${address.pincode})"
            tvName.text = address.name ?: ""
            tvMobile.text = address.mobile_number ?: ""
            tvCompleteAddress.text = completeAddress

            if (address.address_type == 1) {
                imageView7.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.ic_home_bg_pnk
                    )
                )
            } else {
                imageView7.setImageDrawable(
                    ContextCompat.getDrawable(
                        context,
                        R.drawable.ic_work_addr
                    )
                )

            }

            if (address.is_primary == 1) {
                checkBoxPrimary.isChecked = true
                previousPosition = holder.absoluteAdapterPosition
            } else {
                checkBoxPrimary.isChecked = false
            }
            if (redirected_from == Enums.addAddress.toString()) {
                layoutAddress.setOnClickListener {
                    addressListener.onBillingAddress(addressList[holder.absoluteAdapterPosition])
                }
                checkBoxPrimary.visibility = View.GONE
            } else {
                checkBoxPrimary.visibility = View.VISIBLE
            }



            checkBoxPrimary.setOnClickListener {
                selectedPosition = holder.absoluteAdapterPosition
                if (previousPosition == -1) {
                    previousPosition = selectedPosition
                } else {
                    addressList[previousPosition].is_primary = 0
                    notifyItemChanged(previousPosition)
                    previousPosition = selectedPosition
                }
                addressList[selectedPosition].is_primary = 1
                notifyItemChanged(selectedPosition)
                addressListener.makePrimary(
                    addressList[selectedPosition]._id ?: ""
                )
            }

            imgDelete.setOnClickListener {
                addressListener.deleteAddress(
                    holder.absoluteAdapterPosition,
                    addressList[holder.absoluteAdapterPosition]._id ?: ""
                )
            }
            imgEdit.setOnClickListener {
                addressListener.editAddress(addressList[holder.absoluteAdapterPosition])
            }

        }

    }

    interface AddressListener {
        fun editAddress(data: AddressData)
        fun deleteAddress(position: Int, _id: String)

        fun makePrimary(id: String)

        fun onBillingAddress(data: AddressData)
    }
}