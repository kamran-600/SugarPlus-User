package com.sugerplus.util

import android.app.Activity
import android.app.DownloadManager
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Environment
import android.text.method.HideReturnsTransformationMethod
import android.text.method.PasswordTransformationMethod
import android.view.View
import android.view.WindowInsetsController
import android.widget.EditText
import android.widget.ImageView
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.sugerplus.R
import com.sugerplus.databinding.CommonActionButtonBinding
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.ui.home.HomeActivity
import java.text.SimpleDateFormat
import java.util.Date

object CommonUtils {
    fun removeFragment(fragmentManager: FragmentManager, tag: String) {
        val fragment: Fragment? = fragmentManager.findFragmentByTag(tag)
        if (fragment != null) {
            fragmentManager.beginTransaction().remove(fragment)
                .commit()
        }
    }

    fun commonActionButton(binding: CommonActionButtonBinding, status: Boolean) {
        if (status) {
            binding.progressCircular11.visibility = View.VISIBLE
            binding.btnAction.visibility = View.INVISIBLE
        } else {
            binding.progressCircular11.visibility = View.INVISIBLE
            binding.btnAction.visibility = View.VISIBLE
        }


    }

    fun logoutUser(context: Context) {
        // context.showToastMessage(context.getString(R.string.your_id_is_blocked))
        SharedPreferenceUtil.getInstance(context).clearPreferences()
        context.startActivity(
            Intent(context, LoginActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }

    fun moveToHome(context: Context) {
        //     context.showToastMessage(context.getString(R.string.your_id_is_blocked))
        SharedPreferenceUtil.getInstance(context).clearPreferences()
        context.startActivity(
            Intent(context, HomeActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TASK)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }


    fun showHidePass(img: ImageView, edit_password: EditText, context: Context) {
        if (edit_password.transformationMethod.equals(PasswordTransformationMethod.getInstance())
        ) {
            //show password
            img.setImageDrawable(ContextCompat.getDrawable(context, R.drawable.ic_eye_off))
            edit_password.transformationMethod = (HideReturnsTransformationMethod.getInstance())
        } else {
            //Hide Password
            img.setImageResource(R.drawable.ic_eye_on)
            edit_password.transformationMethod = (PasswordTransformationMethod.getInstance())
        }


    }

    @RequiresApi(Build.VERSION_CODES.R)
    fun changeStatusBar(activity: Activity) {
        activity.window.insetsController?.setSystemBarsAppearance(
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,
            WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
        )
    }

    fun pdfDownload(url: String, activity: Activity) {
        // var url = "https://www.tutorialspoint.com/android/android_tutorial.pdf"
        val request = DownloadManager.Request(Uri.parse(url + ""))
        request.setTitle("Sugar Plus")
        request.setMimeType("application/pdf")
        request.allowScanningByMediaScanner()
        request.setAllowedOverMetered(true)
        request.setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE_NOTIFY_COMPLETED)
        request.setDestinationInExternalPublicDir(
            Environment.DIRECTORY_DOWNLOADS,
            "sugarplus/${request.setTitle("sugar_plus.pdf")}"
        )
        val downloadManager =
            activity.getSystemService(AppCompatActivity.DOWNLOAD_SERVICE) as DownloadManager
        downloadManager.enqueue(request)
    }

    fun reviewDate(date: String): String {
        val data = date.split("T")
        val inputFormat = SimpleDateFormat("yyyy-MM-dd")
        val date1 = inputFormat.parse(data[0])
        val outputFormat = SimpleDateFormat("dd/MMM/yyyy")
        return outputFormat.format(date1).toString()
    }
}