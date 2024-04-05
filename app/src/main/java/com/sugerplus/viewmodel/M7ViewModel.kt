package com.sugerplus.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.request.subSubCategoryRequest
import com.sugerplus.response.ChangePasswordResponse
import com.sugerplus.response.ClearAllNotificationResponse
import com.sugerplus.response.ContactUsResponse
import com.sugerplus.response.FaqResponse
import com.sugerplus.response.MarkAllReadNotificationResponse
import com.sugerplus.response.NotificationListResponse
import com.sugerplus.response.ReadMarkResponse
import com.sugerplus.response.ResponsePrivacy
import com.sugerplus.response.SocialLoginResponse
import com.sugerplus.response.SubmitContact_UsResponse
import com.sugerplus.response.subsubCategoryResponse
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
    fun changePassword(access_token: String,language: String, current_password: String,new_password:String) {
        disposable = api.changePassword(access_token = access_token,
            language,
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
    fun submitContact(access_token: String,language: String, full_name: String, email: String,contact_number:String,message:String) {
        disposable = api.submitContact(
            access_token = access_token,
            language,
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
    fun faqApi(language: String) {
        disposable = api.faq(language = language)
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

    val responseNotificationList = MutableLiveData<NotificationListResponse>()
    fun notificationList(access_token:String,language:String) {
        disposable = api.notificationList(access_token = access_token, language =language )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseNotificationList.value = it
            }, {
                error.value = it
            })

    }

    val responseReadMark = MutableLiveData<ReadMarkResponse>()
    fun readMark(access_token: String,language: String,id:String) {
        disposable = api.readNotification(access_token = access_token,language, _id = id)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseReadMark.value = it
            }, {
                error.value = it
            })

    }
    val responseMarkAllRead = MutableLiveData<MarkAllReadNotificationResponse>()
    fun markAllReadNotification(access_token: String,language: String) {
        disposable = api.markAllReadNotification(access_token = access_token, language =language )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseMarkAllRead.value = it
            }, {
                error.value = it
            })

    }

    val responseClearAllNotification = MutableLiveData<ClearAllNotificationResponse>()
    fun clearAllNotification(access_token: String,language: String) {
        disposable = api.clearAllNotification(access_token = access_token,language)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseClearAllNotification.value = it
            }, {
                error.value = it
            })

    }

    val responseContactUs = MutableLiveData<ContactUsResponse>()
    fun contactUsApi(access_token: String,language: String,status:String) {
        disposable = api.contactUS(access_token = access_token,language, status = status)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseContactUs.value = it
            }, {
                error.value = it
            })

    }

    val responsePrvacy = MutableLiveData<ResponsePrivacy>()
    fun privacyPolicy(access_token: String,language: String, status: String) {
        disposable = api.privacyPolicy(access_token = access_token,language, status = status)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responsePrvacy.value = it
            }, {
                error.value = it
            })

    }

}