package com.sugerplus.viewmodel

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
import com.sugerplus.webservice.ApiInterface
import com.sugerplus.webservice.Retrofit
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers


open class M2ViewModel : ViewModel(){
    lateinit var disposable: Disposable
    val api : ApiInterface by lazy {
        Retrofit.createBaseApiService()
    }

    var error = MutableLiveData<Throwable>()
    var progress = MutableLiveData<Boolean>()



    val bannerResponse = MutableLiveData<BannerResponse>()

    fun banner_list() {
        disposable = api.banner_list()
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
                })
    }

    val categoryListResponse = MutableLiveData<CommonRes<CategoriesDetails>>()

    fun category_list() {
        disposable = api.category_list()
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                categoryListResponse.value = it
            },
                {
                    error.value = it
                })
    }

    val subcategoryResponse = MutableLiveData<CommonRes<SubcategoriesDetails>>()

    fun sub_category_list(model: SubcategoryRequest) {
        disposable = api.sub_category_list(model)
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
                })
    }

    val productListResponse = MutableLiveData<CommonRes<ProductDetails>>()
    fun getProductList(params: HashMap<Any?, Any?>) {
        disposable = api.getProductList(params)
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
    fun getProductDetails(params: HashMap<Any?, Any?>) {
        disposable = api.getProductDetails(params)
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