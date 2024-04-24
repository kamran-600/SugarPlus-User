package com.sugerplus.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.sugerplus.R
import com.sugerplus.databinding.TextSubcatogaryBinding
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.categoryListRespnse
import com.sugerplus.response.subsubCategoryResponse
import com.sugerplus.util.SharedPreferenceUtil

class SubcategoriesAdapter2(
    val context: Context,
    var click: ItemClickListener,
    val list: ArrayList<categoryListRespnse.Response>?=null,
    var subCatId: String,
    val listSub: ArrayList<subsubCategoryResponse.Response>?=null
) :
    RecyclerView.Adapter<SubcategoriesAdapter2.MyViewHolder>() {
     var selectedPosition = -1
    /*
     private lateinit var listener11: ItemClickListener
      */
    inner class MyViewHolder(val binding: TextSubcatogaryBinding) :
        RecyclerView.ViewHolder(binding.root)
    /*
    fun setListener(listtt: ItemClickListener) {
         listener11 = listtt
     }
 */
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        val binding = TextSubcatogaryBinding.inflate(LayoutInflater.from(context), parent, false)
        return MyViewHolder(binding)
    }

    override fun getItemCount(): Int {
        if (!list.isNullOrEmpty())
        return list.size + 1
        else
            return (listSub?.size?:0)+1
    }
    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.binding.apply {
            if (!list.isNullOrEmpty()) {
                if (position == 0) {
                    if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                        textView.text = "جميع المنتجات"
                    } else {
                        textView.text = "All product"
                    }

                    /*if (subCatId.isNotEmpty() && subCatId == list[position]._id)*/
                    if (list[position]._id.isNullOrEmpty()) {
                        selectedPosition = holder.absoluteAdapterPosition
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.pink_line
                            )
                        )
                        subCatId = "heugugffdf"
                    } else {
                        if (selectedPosition == position) {
                            imageView2.setImageDrawable(
                                ContextCompat.getDrawable(
                                    context,
                                    R.drawable.pink_line
                                ))
                        } else {
                            imageView2.setImageDrawable(
                                ContextCompat.getDrawable(
                                    context,
                                    R.drawable.profile_container_bg
                                ))
                        }
                    }
                } else {

                    if (subCatId.isNotEmpty() && subCatId == list[position - 1]._id) {
                        selectedPosition = holder.absoluteAdapterPosition
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.pink_line
                            )
                        )
                        subCatId = "heugugffdf"
                    }
                    /*  if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                    textView.text = list[position - 1].name_ar ?: ""
                } else {*/
                    textView.text = list[position - 1].name ?: ""
                    /* }*/
                    if (selectedPosition == position) {
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.pink_line
                            )
                        )
                    } else {
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.profile_container_bg
                            )
                        )
                    }
                }
                mainLayout.setOnClickListener {
                    if (position == 0) {
                        selectedPosition = holder.absoluteAdapterPosition
                        "".let { it1 -> click.onItemClick(it1) }
                        notifyDataSetChanged()
                    } else {
                        selectedPosition = holder.absoluteAdapterPosition
                        list[position - 1]._id?.let { it1 -> click.onItemClick(it1) }
                        notifyDataSetChanged()
                    }
                }

            }
            else{

                if (position == 0) {
                    if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                        textView.text = "جميع المنتجات"
                    } else {
                        textView.text = "All product"
                    }

                    /*if (subCatId.isNotEmpty() && subCatId == list[position]._id)*/
                    if (listSub?.get(position)?._id.isNullOrEmpty()) {
                        selectedPosition = holder.absoluteAdapterPosition
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.pink_line
                            )
                        )
                        subCatId = "heugugffdf"
                    } else {
                        if (selectedPosition == position) {
                            imageView2.setImageDrawable(
                                ContextCompat.getDrawable(
                                    context,
                                    R.drawable.pink_line
                                )
                            )
                        } else {
                            imageView2.setImageDrawable(
                                ContextCompat.getDrawable(
                                    context,
                                    R.drawable.profile_container_bg
                                )
                            )
                        }
                    }
                } else {

                    if (subCatId.isNotEmpty() && subCatId == listSub?.get(position - 1)?._id  ) {
                        selectedPosition = holder.absoluteAdapterPosition
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.pink_line
                            )
                        )
                        subCatId = "heugugffdf"
                    }
                    /*  if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                    textView.text = list[position - 1].name_ar ?: ""
                } else {*/
                    textView.text = listSub?.get(position - 1)?.name ?: ""
                    /* }*/
                    if (selectedPosition == position) {
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.pink_line
                            )
                        )
                    } else {
                        imageView2.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.profile_container_bg
                            )
                        )
                    }
                }
                mainLayout.setOnClickListener {
                    if (position == 0) {
                        selectedPosition = holder.absoluteAdapterPosition
                        "".let { it1 -> click.onItemClick(it1) }
                        notifyDataSetChanged()
                    } else {
                        selectedPosition = holder.absoluteAdapterPosition
                        listSub?.get(position - 1)?._id?.let { it1 -> click.onItemClick(it1) }
                        notifyDataSetChanged()
                    }
                }

            }
        }
    }

    interface ItemClickListener {
        fun onItemClick(subsubCatId: String)

    }
}