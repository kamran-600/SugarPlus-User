package com.sugerplus.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.request.SubcategoryRequest
import com.sugerplus.response.BannerResponse
import com.sugerplus.response.BaseReponse2
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.response.CommonRes
import com.sugerplus.response.ProductDetails
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.UserDetails
import com.sugerplus.util.Enums
import com.sugerplus.webservice.ApiInterface
import com.sugerplus.webservice.Retrofit
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import kotlin.math.log


open class M2ViewModel : ViewModel(){
    lateinit var disposable: Disposable
    val api : ApiInterface by lazy {
        Retrofit.createBaseApiService()
    }

    var error = MutableLiveData<Throwable>()
    var progress = MutableLiveData<Boolean>()



    val bannerResponse = MutableLiveData<BannerResponse>()

    fun banner_list(token:String) {
        disposable = api.banner_list(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                bannerResponse.value = it
            },
                {
                    error.value = it
                }
            )
    }

    val categoryListResponse = MutableLiveData<CommonRes<CategoriesDetails>>()

    fun category_list(token: String) {
        disposable = api.category_list(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe(
                {
                    categoryListResponse.value = it
                },
                {
                    error.value = it
                },{
                    Log.e("TAG", "category_list: ")
                }

            )
    }

    val subcategoryResponse = MutableLiveData<CommonRes<SubcategoriesDetails>>()

    fun sub_category_list(token: String,catId:String ) {
        val params =HashMap<Any?,Any?>()
        params[Enums.category_id.toString()] = catId
        disposable = api.sub_category_list(access_token =token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                subcategoryResponse.value = it
            },
                {
                    error.value = it
                }
            )
    }

    val productListResponse = MutableLiveData<CommonRes<ProductDetails>>()
    fun getProductList(token: String,params: HashMap<Any?, Any?>) {
        disposable = api.getProductList(token,params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                productListResponse.value = it
            }, {
                error.value = it
            })
    }

    val productDetailsRes = MutableLiveData<BaseReponse2<ProductDetails>>()
    fun getProductDetails(token: String,params: HashMap<Any?, Any?>) {
        disposable = api.getProductDetails(token,params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                productDetailsRes.value = it
            }, {
                error.value = it
            })
    }

    val signupRes = MutableLiveData<BaseReponse2<UserDetails>>()
    fun doSignup(params: HashMap<Any?, Any?>) {
        disposable = api.doSignup(params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                signupRes.value = it
            }, {
                error.value = it
            })
    }

    val loginRes = MutableLiveData<BaseReponse2<UserDetails>>()
    fun doLogin(params: HashMap<Any?, Any?>) {
        disposable = api.doLogin(params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                loginRes.value = it
            }, {
                error.value = it
            })
    }

}