package com.sugerplus.viewmodel

import android.app.Activity
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.request.RequestPayment
import com.sugerplus.response.AddRemoveCartRes
import com.sugerplus.response.AddRemoveFavoriteRes
import com.sugerplus.response.AddToCartData
import com.sugerplus.response.AddressData
import com.sugerplus.response.BaseReponse2
import com.sugerplus.response.CancelData
import com.sugerplus.response.CartData
import com.sugerplus.response.CartRes
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.response.ChangePasswordResponse
import com.sugerplus.response.CommonRes
import com.sugerplus.response.CouponData
import com.sugerplus.response.HomePageRes
import com.sugerplus.response.InvoiceRes
import com.sugerplus.response.OrderHistoryData
import com.sugerplus.response.PlaceOrderRes
import com.sugerplus.response.ProductData
import com.sugerplus.response.ProductDetails
import com.sugerplus.response.RecentSearch
import com.sugerplus.response.ResponsePayment
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.SubmitContact_UsResponse
import com.sugerplus.response.UserDetails
import com.sugerplus.ui.order.PaymentActivity
import com.sugerplus.util.Enums
import com.sugerplus.webservice.ApiInterface
import com.sugerplus.webservice.Retrofit
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import okhttp3.MultipartBody


open class M7ViewModel : ViewModel() {
    lateinit var disposable: Disposable
    val api: ApiInterface by lazy {
        Retrofit.createBaseApiService() }

    var error = MutableLiveData<Throwable>()
    var progress = MutableLiveData<Boolean>()
    val responseChangePassword = MutableLiveData<ChangePasswordResponse>()
    fun changePassword(access_token: String, current_password: String,new_password:String) {
        disposable = api.changePassword(access_token = access_token,
            current_password = current_password,
            new_password = new_password)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseChangePassword.value = it
            }, {
                error.value = it
            })

    }

    val responseContactUS = MutableLiveData<SubmitContact_UsResponse>()
    fun submitContact(access_token: String, full_name: String, email: String,contact_number:String,message:String) {
        disposable = api.submitContact(
            access_token = access_token,
            full_name = full_name,
            email =email,
            contact_number =contact_number,
            message =message,

        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseContactUS.value = it
            }, {
                error.value = it
            })

    }

}