package com.sugerplus.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.response.ChangePasswordResponse
import com.sugerplus.response.FaqResponse
import com.sugerplus.response.SocialLoginResponse
import com.sugerplus.response.SubmitContact_UsResponse
import com.sugerplus.webservice.ApiInterface
import com.sugerplus.webservice.Retrofit
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers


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

    val responseFaq = MutableLiveData<FaqResponse>()
    fun faqApi() {
        disposable = api.faq()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseFaq.value = it
            }, {
                error.value = it
            })

    }
}