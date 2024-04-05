package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.FaqItemBinding
import com.sugerplus.response.FaqResponse

class FaqAdapter(var list: ArrayList<FaqResponse.Response>) :
    RecyclerView.Adapter<FaqAdapter.ViewHolder>() {
    var selectedPosition = -1

    inner class ViewHolder(val binding: FaqItemBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            FaqItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.itemView.apply {
            holder.binding.tvQuestion.text = list[position].question
            holder.binding.tvAnswer.text = list[position].answer

        }
        if (selectedPosition == position) {
            if (holder.binding.tvAnswer.visibility == View.VISIBLE) {
                holder.binding.tvAnswer.visibility = View.GONE
                holder.binding.tvQuestion.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.faq_forward,
                    0
                );
            } else {
                holder.binding.tvAnswer.visibility = View.VISIBLE
                holder.binding.tvQuestion.setCompoundDrawablesWithIntrinsicBounds(
                    0,
                    0,
                    R.drawable.faq_dropdown_pink,
                    0
                );
            }
        } else {
            holder.binding.tvAnswer.visibility = View.GONE
            holder.binding.tvQuestion.setCompoundDrawablesWithIntrinsicBounds(
                0,
                0,
                R.drawable.faq_forward,
                0
            );
        }
        holder.binding.ccfaq.setOnClickListener {
            selectedPosition = position
            notifyDataSetChanged()
        }
    }

    override fun getItemCount(): Int {
        return list.size
    }

}
