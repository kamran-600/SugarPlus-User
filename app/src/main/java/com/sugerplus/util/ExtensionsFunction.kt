package com.sugerplus.util

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Color
import android.net.Uri
import android.os.Build
import android.view.View
import android.view.WindowManager
import android.view.animation.AnimationUtils
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import android.widget.ToggleButton
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import retrofit2.HttpException
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.request.RequestOptions
import com.sugerplus.R
import com.sugerplus.model.ErrorBean

//-----------------Define Your Extension function here: DeveloperDaya-------------------------------------//

fun showToast(context: Context, msg: String) {
    Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
}


fun AppCompatActivity.moveActivity(activity: Activity) {
    startActivity(Intent(this, activity::class.java))
}

fun AppCompatActivity.moveActivityF(activity: Activity) {
    startActivity(Intent(this, activity::class.java))
    finishAffinity()
}


fun AppCompatActivity.moveActivityWithData(msg: String, activity: Activity) {
    startActivity(
        Intent(this, activity::class.java)
            .putExtra("key1", msg)
    )
}


/*
fun AppCompatActivity.showToastConnection() {
    Toast.makeText(this, getText(R.string.please_enable_connections), Toast.LENGTH_LONG)
        .show()
}
*/


fun displayErrorMessage(context: Context, exception: HttpException) {
    try {
        val errorBody = Gson().fromJson(
            exception.response()!!.errorBody()!!.charStream(),
            ErrorBean::class.java
        )
        showToast(context, errorBody.message)

    } catch (e: Exception) {
        showToast(context, context.getString(R.string.something_went_wrong))
    }
}

fun setBitmapImage(img: ImageView, it: Bitmap) {
    img.setImageBitmap(it)
}

fun setUriImage(img: ImageView, it: Uri) {
    img.setImageURI(it)
}


fun View.onClickMove(activity: Activity) {
    this.setOnClickListener {
        context.startActivity(Intent(this.context, activity::class.java))
    }
}


fun View.click(action: () -> Unit) {
    this.setOnClickListener {
        action.invoke()
    }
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







