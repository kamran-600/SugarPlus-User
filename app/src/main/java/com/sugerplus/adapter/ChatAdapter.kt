package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.ItemChatBinding
import com.sugerplus.request.Chats
import com.sugerplus.util.SharedPreferenceUtil

class ChatAdapter(var supportArray: ArrayList<Chats>? = null) :
    RecyclerView.Adapter<ChatAdapter.ViewHolder>() {
    inner class ViewHolder(val binding: ItemChatBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            ItemChatBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemView.apply {
            if (supportArray?.get(position)?.senderid == SharedPreferenceUtil.getInstance(context).id) {
                holder.binding.mSenderMessage.text=supportArray?.get(position)?.message
                Glide.with(context).load(supportArray?.get(position)?.senderImage).placeholder(R.drawable.user).into(holder.binding.ivSenderImage)
                holder.binding.ccReciver.visibility = View.GONE
                holder.binding.ccSender.visibility = View.VISIBLE
            }else{
                holder.binding.mSenderMessage.text=supportArray?.get(position)?.message
                Glide.with(context).load(supportArray?.get(position)?.senderImage).placeholder(R.drawable.user).into(holder.binding.ivReciverImage)
                holder.binding.ccReciver.visibility = View.VISIBLE
                holder.binding.ccSender.visibility = View.GONE
            }
        }
    }

    override fun getItemCount(): Int {
        return supportArray?.size ?: 0
    }
}
