package com.sugerplus.util

import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.util.Log
import android.view.LayoutInflater
import android.widget.TextView
import android.widget.Toast
import com.sugerplus.R
import com.sugerplus.model.ErrorBean
import com.sugerplus.ui.auth.LoginActivity
import com.sugerplus.util.GsonUtil.getGsonInstance
import retrofit2.HttpException
import java.net.ConnectException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

object ErrorUtil {
    val TAG = ErrorUtil::class.simpleName

    fun handlerGeneralError(context: Context?, throwable: Throwable) {
        Log.e(TAG, "Error: ${throwable.message}")
        throwable.printStackTrace()

        if (context == null) return

        when (throwable) {
            //For Display Toast

            is ConnectException -> Toast.makeText(
                context,
                "Network Error PLease Try Later ",
                Toast.LENGTH_SHORT
            ).show()

            is SocketTimeoutException -> Toast.makeText(
                context,
                "Connection Lost PLease Try Later",
                Toast.LENGTH_SHORT
            ).show()

            is UnknownHostException, is InternalError -> Toast.makeText(
                context,
                "Server Error PLease Try Later",
                Toast.LENGTH_SHORT
            ).show()

            is HttpException -> {
                try {
                    when (throwable.code()) {
                        401 -> {
                            //Logout
                            displayError(context, throwable)

                        }

                        405 -> {
                            displayError(context, throwable)
                            CommonUtils.logoutUser(context)
                            Toast.makeText(context, "Your Id has been blocked", Toast.LENGTH_LONG).show()
                        }

                        else -> {
                            displayError(context, throwable)
                        }
                    }
                } catch (exception: Exception) {
                    Log.e("error", exception.toString())
                }
            }

            else -> {
                Toast.makeText(
                    context, "something went wrong",
                    Toast.LENGTH_LONG
                ).show()
            }

        }
    }


    private fun displayError(context: Context, exception: HttpException) {
        Log.i(TAG, "displayError()")
        try {
            val errorBody = getGsonInstance().fromJson(
                exception.response()!!.errorBody()?.charStream(),
                ErrorBean::class.java
            )
            if (errorBody.message.contains("Invalid access_token")){
                showDialog(context)
            }
            else
            Toast.makeText(context, errorBody.message, Toast.LENGTH_SHORT).show()

        } catch (e: Exception) {
            Log.e("MyExceptions", e.message!!)
            Toast.makeText(
                context, "error_exception",
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    fun showDialog(context: Context){
        var dialog=AlertDialog.Builder(context).create()
        val v=LayoutInflater.from(context).inflate(R.layout.fragment_message_dialog,null)
        dialog.window?.setBackgroundDrawableResource(android.R.color.transparent)
            dialog.apply {
              dialog.setView(v)
                setCancelable(false)
                val txt=v.findViewById<TextView>(R.id.tv_message)
                val btn=v.findViewById<TextView>(R.id.btn_okay)
                txt.text="You are logged in another device"
                btn.setOnClickListener {
                    CommonUtils.logoutUser(context)
                }
            }.show()
        }

    }


