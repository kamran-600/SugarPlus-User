package com.sugerplus.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.view.View
import android.view.animation.AnimationUtils
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.google.gson.Gson
import com.sugerplus.R
import com.sugerplus.model.ErrorBean
import retrofit2.HttpException

//-----------------Define Your Extension function here: DeveloperDaya-------------------------------------//


fun <T> AppCompatActivity.moveActivity(activity: Class<T>) {
    startActivity(Intent(this, activity))
}




enum class StatusBarState {
    Light, Dark
}


fun displayErrorMessage(context: Context, exception: HttpException) {
    try {
        val errorBody = Gson().fromJson(
            exception.response()!!.errorBody()!!.charStream(),
            ErrorBean::class.java
        )
        context.showToastMessage(errorBody.message)

    } catch (e: Exception) {
        context.showToastMessage(context.getString(R.string.something_went_wrong))
    }
}


fun setBitmapImage(img: ImageView, it: Bitmap) {
    img.setImageBitmap(it)
}

fun setUriImage(img: ImageView, it: Uri) {
    img.setImageURI(it)
}




fun Context.showToastMessage(message: String, duration: Int = Toast.LENGTH_SHORT) {
    Toast.makeText(this, message, duration).show()
}


fun View.setAnim(context: Context, anim: Int) {
    val fadeInAnimation = AnimationUtils.loadAnimation(context, anim)
    this.startAnimation(fadeInAnimation)
}


fun loadImage(context: Context, imageUrl: String, imageView: ImageView) {
    val requestOptions = RequestOptions()
        .diskCacheStrategy(DiskCacheStrategy.ALL)
    Glide.with(context)
        .load(imageUrl)
        .apply(requestOptions)
        .into(imageView)
}







