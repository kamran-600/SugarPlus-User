package com.sugerplus.viewmodel

import android.app.Activity
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.request.RequestPayment
import com.sugerplus.request.checkout_url
import com.sugerplus.request.subSubCategoryRequest
import com.sugerplus.response.*
import com.sugerplus.ui.order.PaymentActivity
import com.sugerplus.util.Enums
import com.sugerplus.webservice.ApiInterface
import com.sugerplus.webservice.Retrofit
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.disposables.Disposable
import io.reactivex.schedulers.Schedulers
import okhttp3.MultipartBody
import org.intellij.lang.annotations.Language


open class M2ViewModel : ViewModel() {
    lateinit var disposable: Disposable
    val api: ApiInterface by lazy {
        Retrofit.createBaseApiService()
    }

    var error = MutableLiveData<Throwable>()
    var progress = MutableLiveData<Boolean>()


    val homePageRes = MutableLiveData<BaseReponse2<HomePageRes>>()
    fun homePage(token: String) {
        disposable = api.homePage(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }
            .subscribe({
                homePageRes.value = it
            },
                {
                    error.value = it
                }
            )
    }

    val categoryListResponse = MutableLiveData<CommonRes<SubcategoriesDetails>>()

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
                }, {
                    Log.e("TAG", "category_list: ")
                }

            )
    }

    val subcategoryResponse = MutableLiveData<CommonRes<SubcategoriesDetails>>()
    fun sub_category_list(token: String, catId: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums.category_id.toString()] = catId
        disposable = api.sub_category_list(access_token = token, params)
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
    fun getProductList(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.getProductList(token,language, params)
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
    fun getProductDetails(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.getProductDetails(token, params)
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

    val forgetRes = MutableLiveData<BaseReponse2<UserDetails>>()
    fun forgetPassword(params: HashMap<Any?, Any?>) {
        disposable = api.forgotPassword(params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                forgetRes.value = it
            }, {
                error.value = it
            })

    }


    val updateRes = MutableLiveData<BaseReponse2<UserDetails>>()
    fun doUpdate(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.doUpdate(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                updateRes.value = it
            }, {
                error.value = it
            })

    }

    val getProfileRes = MutableLiveData<BaseReponse2<UserDetails>>()
    fun getProfile(token: String) {
        disposable = api.getProfile(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                getProfileRes.value = it
            }, {
                error.value = it
            })
    }

    val addFavoritesRes = MutableLiveData<BaseReponse2<AddRemoveFavoriteRes>>()
    fun addRemoveFavorite(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.addRemoveFavorite(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                addFavoritesRes.value = it
            }, {
                error.value = it
            })

    }


    val favoriteListRes = MutableLiveData<CommonRes<ProductDetails>>()
    fun favoriteList(token: String) {
        disposable = api.favoriteList(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                favoriteListRes.value = it
            }, {
                error.value = it
            })

    }

    val searchRes = MutableLiveData<BaseReponse2<ProductData>>()
    fun search(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.search(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                searchRes.value = it
            }, {
                error.value = it
            })

    }


    val recentSearchRes = MutableLiveData<CommonRes<RecentSearch>>()
    fun recentSearchList(token: String) {
        disposable = api.searchList(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                recentSearchRes.value = it
            }, {
                error.value = it
            })

    }

    val clearRecentSearch = MutableLiveData<clearResponse>()
    fun clearRecentSearch(token: String) {
        disposable = api.searchClear(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                clearRecentSearch.value = it
            }, {
                error.value = it
            })

    }

    val deleteRecentSearch = MutableLiveData<BaseReponse2<RecentSearch>>()
    fun deleteRecentSearch(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.searchDelete(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                deleteRecentSearch.value = it
            }, {
                error.value = it
            })

    }

    val notifyRes = MutableLiveData<BaseReponse2<RecentSearch>>()
    fun notifyProduct(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.notifyProduct(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                notifyRes.value = it
            }, {
                error.value = it
            })
    }

    val uploadImageRes = MutableLiveData<BaseReponse2<String>>()
    fun uploadImage(token: String, image: MultipartBody.Part) {
        disposable = api.uploadImage(token, image)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                uploadImageRes.value = it
            }, {
                error.value = it
            })
    }


    val cartResponse = MutableLiveData<BaseReponse2<CartRes>>()
    fun getCartItem(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.getCart(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                cartResponse.value = it
            }, {
                error.value = it
            })
    }

    val buyNowResponse = MutableLiveData<BaseReponse2<CartRes>>()
    fun getBuyNow(token: String? = null, params: HashMap<Any?, Any?>) {
        disposable = api.getBuyNow(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                buyNowResponse.value = it
            }, {
                error.value = it
            })
    }

    val addToCartRes = MutableLiveData<BaseReponse2<AddToCartData>>()
    fun addToCart(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.addToCart(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ addToCartRes.value = it }, { error.value = it })
    }

    val incrementRes = MutableLiveData<BaseReponse2<AddRemoveCartRes>>()
    fun incrementCartItem(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.incrementCartItem(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ incrementRes.value = it }, { error.value = it })
    }

    val decrementRes = MutableLiveData<BaseReponse2<AddRemoveCartRes>>()
    fun decrementCartItem(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.decreaseCartItem(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ decrementRes.value = it }, { error.value = it })
    }

    val deleteCartRes = MutableLiveData<BaseReponse2<AddRemoveCartRes>>()
    fun deleteCartItem(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.deleteCartItem(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ deleteCartRes.value = it }, { error.value = it })
    }

    val addAddressRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun addAddress(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.addAddress(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ addAddressRes.value = it }, { error.value = it })
    }

    val editAddressRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun editAddress(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.editAddress(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ editAddressRes.value = it }, { error.value = it })
    }

    val getAddressListRes = MutableLiveData<CommonRes<AddressData>>()
    fun getAddress(token: String) {
        disposable = api.getAddress(token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ getAddressListRes.value = it }, { error.value = it })
    }

    val deleteAddressRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun deleteAddress(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.deleteAddress(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ deleteAddressRes.value = it }, { error.value = it })
    }


    val makePrimaryRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun makePrimary(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.makePrimary(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ makePrimaryRes.value = it }, { error.value = it })
    }

    val getCouponRes = MutableLiveData<CommonRes<CouponData>>()
    fun getCoupon(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.getCoupon(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ getCouponRes.value = it }, { error.value = it })
    }

    val placeOrderRes = MutableLiveData<BaseReponse2<PlaceOrderRes>>()
    fun placeOrder(token: String, params: PlaceOrderModel) {
        disposable = api.placeOrder(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ placeOrderRes.value = it }, { error.value = it })
    }

    val placeOrderBuyNowRes = MutableLiveData<BaseReponse2<PlaceOrderRes>>()
    fun placeOrderBuyNow(token: String, params: PlaceOrderModel) {
        disposable = api.placeOrderBuyNow(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ placeOrderBuyNowRes.value = it }, { error.value = it })
    }

    val confirmOrderRes = MutableLiveData<ResponsePayment>()
    fun confirmOrder(token: String, request: RequestPayment) {
        disposable = api.confirmOrder(token, request)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                confirmOrderRes.value = it
            }, {
                error.value = it
            })
    }


    val reviewRes = MutableLiveData<ResponsePayment>()
    fun getReviewList(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.getReview(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                reviewRes.value = it
            }, {
                error.value = it
            })
    }

    val orderHistoryRes = MutableLiveData<CommonRes<OrderHistoryData>>()
    fun orderHistory(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.orderHistory(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                orderHistoryRes.value = it
            }, {
                error.value = it
            })
    }

    val cancelOrderRes = MutableLiveData<BaseReponse2<CancelData>>()
    fun cancelOrder(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.cancelOrder(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                cancelOrderRes.value = it
            }, {
                error.value = it
            })
    }

    val rateProductRes = MutableLiveData<BaseReponse2<OrderHistoryData>>()
    fun rateProduct(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.giveRating(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                rateProductRes.value = it
            }, {
                error.value = it
            })
    }

    val invoiceRes = MutableLiveData<BaseReponse2<InvoiceRes>>()
    fun generateInvoice(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.generateInvoice(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                invoiceRes.value = it
            }, {
                error.value = it
            })
    }

    val applyPromocodeRes = MutableLiveData<BaseReponse2<CouponData>>()
    fun applyPromocode(token: String, params: HashMap<Any?, Any?>) {
        disposable = api.applyPromocode(token, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                applyPromocodeRes.value = it
            }, {
                error.value = it
            })

    }
    val responseSocialLogin = MutableLiveData<SocialLoginResponse>()
    fun socialLogin(social_id:String,social_type:String,device_token:String,device_type:String,full_name:String,email:String,first_name:String,last_name:String,profile_image:String) {
        disposable = api.socialLogin(
            social_id = social_id,
            social_type =social_type,
            device_token = device_token,
            device_type = device_type,
            full_name =full_name,
            email =email,
            first_name = first_name,
            last_name = last_name,
            profile_image = profile_image
        )
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                responseSocialLogin.value = it
            }, {
                error.value = it
            })

    }
    val subsubCategoryresponse = MutableLiveData<subsubCategoryResponse>()
    fun subsubCategoryAPi(access_token: String, request: subSubCategoryRequest) {
        disposable = api.subsubCategory(access_token = access_token,request)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                subsubCategoryresponse.value = it
            }, {
                error.value = it
            })

    }

    val checkoutresponse = MutableLiveData<checkout_urlResponse>()
    fun checkoutAPi(request: checkout_url) {
        disposable = api.checkout( request)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                checkoutresponse.value = it
            }, {
                error.value = it
            })

    }

    val NotificationSendAdminResponse = MutableLiveData<NotificationAdminForChatResponse>()
    fun notificationSendAdmin(access_token:String) {
        disposable = api.notificationSendAdmin(access_token = access_token)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                NotificationSendAdminResponse.value = it
            }, {
                error.value = it
            })

    }

}