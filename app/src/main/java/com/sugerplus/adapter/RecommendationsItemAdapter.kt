package com.sugerplus.adapter

import android.annotation.SuppressLint
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.sugerplus.R
import com.sugerplus.databinding.RecomendationItemBinding
import com.sugerplus.response.ProductDetails
import com.sugerplus.ui.other.MessageDialog
import com.sugerplus.util.Enums
import com.sugerplus.util.SharedPreferenceUtil


class RecommendationsItemAdapter(
    val context: Context,
    val list: ArrayList<ProductDetails>,
    val type: String
) :
    RecyclerView.Adapter<RecommendationsItemAdapter.ViewHolder>() {
    private lateinit var listener22: ProductItemClickListener
    private lateinit var messageDialog: MessageDialog


    inner class ViewHolder(val binding: RecomendationItemBinding) :
        RecyclerView.ViewHolder(binding.root)


    fun setListener(list: ProductItemClickListener) {
        listener22 = list

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding =
            RecomendationItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    @SuppressLint("ResourceAsColor", "StringFormatInvalid")
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        holder.binding.apply {
            //Picasso.get().load(list[position].title_image).into(imglatestItem)
            if (SharedPreferenceUtil.getInstance(context).language == "ar") {
                if (list[position].name_ar != null) {
                    tvProductname.text = list[position].name_ar ?: ""
                } else {
                    tvProductname.text = list[position].name ?: ""
                }
                if (list[position].subtitle_ar != null) {
                    tvLorem.text = list[position].subtitle_ar
                } else {
                    tvLorem.text = list[position].subtitle
                }
            } else {
                tvProductname.text = list[position].name ?: ""
                tvLorem.text = list[position].subtitle
            }
            Glide.with(context).load(list[position].title_image).placeholder(R.drawable.item_img_bg)
                .into(imglatestItem)

            if ((list[position].mrp!! > list[position].selling_price!!)) {
                tvpriceFour.text = "${ context.resources.getString(R.string.sarr)} ${(list[position].mrp?.toInt())}"
                tvSelingPrice.text ="${ context.resources.getString(R.string.sarr)} ${(list[position].selling_price?.toInt())}"
            } else {
                tvSelingPrice.text ="${ context.resources.getString(R.string.sarr)} ${(list[position].selling_price?.toInt())}"
                tvSelingPrice.setTextColor(context.resources.getColor(R.color.black))
            }


            if (list[position].avg_rating != null) {
                if (list[position].avg_rating == 0.0) {
                    tvRating.text = "0"
                } else {
                    tvRating.text = String.format("%.1f", list[position].avg_rating)
                }
            }else{
                tvRating.text = "0"
            }
            mainLayout.setOnClickListener {
                list[position]._id?.let { it1 ->
                    listener22.onProductItemClick(it1)
                }
            }
            if (type == Enums.favorites.toString()) {
                favorite.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.ic_delete))
                favorite.setOnClickListener {
                    list[position]._id?.let { it1 ->
                        listener22.onFavoriteClick(it1, holder.absoluteAdapterPosition)
                    }
                }
            } else {
                if (list[position].is_favourite == true) {
                    favorite.setImageDrawable(
                        ContextCompat.getDrawable(
                            context,
                            R.drawable.ic_heart_favorites_on
                        )
                    )
                } else {
                    favorite.setImageDrawable(
                        ContextCompat.getDrawable(
                            context,
                            R.drawable.ic_heart_off
                        )
                    )
                }
                favorite.setOnClickListener {
                    if (SharedPreferenceUtil.getInstance(context).accessToken.isEmpty()) {
                        listener22.showMessage()
                        return@setOnClickListener
                    }
                    if (list[position].is_favourite == true) {
                        favorite.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.ic_heart_off
                            )
                        )
                        list[position].is_favourite = false
                    } else {
                        favorite.setImageDrawable(
                            ContextCompat.getDrawable(
                                context,
                                R.drawable.ic_heart_favorites_on
                            )
                        )
                        list[position].is_favourite = true
                    }
                    list[position]._id?.let { it1 ->
                        listener22.onFavoriteClick(it1, holder.absoluteAdapterPosition)
                    }
                }
            }
            if (list[position].is_available == true) {
                tvAdd.background = ContextCompat.getDrawable(context, R.drawable.add_bg)
                tvAdd.text = context.getString(R.string.add)
                tvAdd.setTextColor(context.getColor(R.color.white))
                tvUnavailable.visibility = View.INVISIBLE
            } else {
                tvAdd.background = ContextCompat.getDrawable(context, R.drawable.bg_notify2)
                tvAdd.text = context.getString(R.string.notify)
                tvAdd.setTextColor(context.getColor(R.color.red))
                tvUnavailable.visibility = View.VISIBLE
                tvAdd.setOnClickListener {
                    if (SharedPreferenceUtil.getInstance(context).accessToken.isEmpty()) {
                        listener22.showMessage()
                    } else {
                        listener22.onNotifyProduct(
                            list[position]._id ?: ""
                        )
                    }
                }
            }

        }


    }

    override fun getItemCount(): Int {
        return list.size
    }

    override fun getItemId(position: Int): Long {
        return super.getItemId(position)

    }

    override fun getItemViewType(position: Int): Int {
        return super.getItemViewType(position)
    }

    interface ProductItemClickListener {
        fun onProductItemClick(id: String)
        fun onFavoriteClick(id: String, position: Int)
        fun onNotifyProduct(id: String)
        fun showMessage()
    }

}
