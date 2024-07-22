package com.sugerplus.viewmodel

import android.app.Activity
import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.request.RequestPayment
import com.sugerplus.request.checkout_url
import com.sugerplus.request.subSubCategoryRequest
import com.sugerplus.request.tamaraPaymentGatewayRequest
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
    fun homePage(token: String,language: String) {
        disposable = api.homePage(token, language =language)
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

    fun category_list(token: String,language: String) {
        disposable = api.category_list(token, language =language)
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
    fun sub_category_list(token: String,language: String, catId: String) {
        val params = HashMap<Any?, Any?>()
        params[Enums.category_id.toString()] = catId
        disposable = api.sub_category_list(access_token = token,language, params,)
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

    fun getProductDetails(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.getProductDetails(token,language, params)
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
    fun doSignup(params: HashMap<Any?, Any?>,language: String) {
        disposable = api.doSignup(params, language = language)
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
    fun doLogin(params: HashMap<Any?, Any?>,language: String) {
        disposable = api.doLogin(params, language = language)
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
    fun forgetPassword(params: HashMap<Any?, Any?>,language: String) {
        disposable = api.forgotPassword(params, language = language)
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
    fun doUpdate(token: String, params: HashMap<Any?, Any?>,language: String) {
        disposable = api.doUpdate(token,language, params)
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
    fun getProfile(token: String,language: String) {
        disposable = api.getProfile(token, language =language)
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
    fun addRemoveFavorite(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.addRemoveFavorite(token, language =language , params)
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
    fun favoriteList(token: String,language: String) {
        disposable = api.favoriteList(token, language =language )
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
    fun search(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.search(token, language =language , params)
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
    fun recentSearchList(token: String,language: String) {
        disposable = api.searchList(token, language = language)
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
    fun clearRecentSearch(token: String,language: String) {
        disposable = api.searchClear(token, language = language)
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
    fun deleteRecentSearch(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.searchDelete(token, language = language, params)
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
    fun notifyProduct(token: String, language: String,params: HashMap<Any?, Any?>) {
        disposable = api.notifyProduct(token, language = language, params)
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
    fun getCartItem(token: String, language: String,params: HashMap<Any?, Any?>) {
        disposable = api.getCart(token,language, params)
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
    fun getBuyNow(token: String? = null, language: String,params: HashMap<Any?, Any?>) {
        disposable = api.getBuyNow(token,language, params)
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
    fun addToCart(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.addToCart(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ addToCartRes.value = it }, { error.value = it })
    }

    val incrementRes = MutableLiveData<BaseReponse2<AddRemoveCartRes>>()
    fun incrementCartItem(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.incrementCartItem(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ incrementRes.value = it }, { error.value = it })
    }

    val decrementRes = MutableLiveData<BaseReponse2<AddRemoveCartRes>>()
    fun decrementCartItem(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.decreaseCartItem(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ decrementRes.value = it }, { error.value = it })
    }

    val deleteCartRes = MutableLiveData<BaseReponse2<AddRemoveCartRes>>()
    fun deleteCartItem(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.deleteCartItem(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ deleteCartRes.value = it }, { error.value = it })
    }

    val addAddressRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun addAddress(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.addAddress(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ addAddressRes.value = it }, { error.value = it })
    }

    val editAddressRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun editAddress(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.editAddress(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ editAddressRes.value = it }, { error.value = it })
    }

    val getAddressListRes = MutableLiveData<CommonRes<AddressData>>()
    fun getAddress(token: String,language: String) {
        disposable = api.getAddress(token,language)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ getAddressListRes.value = it }, { error.value = it })
    }

    val deleteAddressRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun deleteAddress(token: String,language: String ,params: HashMap<Any?, Any?>) {
        disposable = api.deleteAddress(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ deleteAddressRes.value = it }, { error.value = it })
    }


    val makePrimaryRes = MutableLiveData<BaseReponse2<AddressData>>()
    fun makePrimary(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.makePrimary(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ makePrimaryRes.value = it }, { error.value = it })
    }

    val getCouponRes = MutableLiveData<CommonRes<CouponData>>()
    fun getCoupon(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.getCoupon(token, language,params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ getCouponRes.value = it }, { error.value = it })
    }

    val placeOrderRes = MutableLiveData<BaseReponse2<PlaceOrderRes>>()
    fun placeOrder(token: String,language: String, params: PlaceOrderModel) {
        disposable = api.placeOrder(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ placeOrderRes.value = it }, { error.value = it })
    }

    val placeOrderBuyNowRes = MutableLiveData<BaseReponse2<PlaceOrderRes>>()
    fun placeOrderBuyNow(token: String,language: String, params: PlaceOrderModel) {
        disposable = api.placeOrderBuyNow(token,language, params)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe { progress.value = true }
            .doOnTerminate { progress.value = false }
            .subscribe({ placeOrderBuyNowRes.value = it }, { error.value = it })
    }

    val confirmOrderRes = MutableLiveData<ResponsePayment>()
    fun confirmOrder(token: String,language: String, request: RequestPayment) {
        disposable = api.confirmOrder(token,language, request)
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
    fun getReviewList(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.getReview(token, language,params)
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
    fun orderHistory(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.orderHistory(token,language, params)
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
    fun cancelOrder(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.cancelOrder(token,language, params)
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
    fun rateProduct(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.giveRating(token,language, params)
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
    fun generateInvoice(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.generateInvoice(token, language,params)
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
    fun applyPromocode(token: String,language: String, params: HashMap<Any?, Any?>) {
        disposable = api.applyPromocode(token,language, params)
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
    fun socialLogin(language: String,social_id:String,social_type:String,device_token:String,device_type:String,full_name:String,email:String,first_name:String,last_name:String,profile_image:String) {
        disposable = api.socialLogin(
            language,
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
    fun subsubCategoryAPi(access_token: String, language: String,request: subSubCategoryRequest) {
        disposable = api.subsubCategory(access_token = access_token,language,request)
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
    fun notificationSendAdmin(access_token:String,language: String) {
        disposable = api.notificationSendAdmin(access_token = access_token,language)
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

    val changeLanguageResponse = MutableLiveData<changeLanguageResponse>()
    fun changeLanguage(access_token:String,language: String) {
        disposable = api.changeLanguage(access_token = access_token,language)
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                changeLanguageResponse.value = it
            }, {
                error.value = it
            })

    }
    val tamaraPaymentgatewayResponse = MutableLiveData<TamaraPaymentGatewayResponse>()
    fun tamaraPaymentgateway(access_token: String, language: String,request: tamaraPaymentGatewayRequest) {
        disposable = api.getTamaraPaymentGateway(access_token = access_token,
            request = request
        ).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                tamaraPaymentgatewayResponse.value = it
            }, {
                error.value = it
            })

    }

    val shipmentOrderTrackResponse = MutableLiveData<shipmentOrderTrackResponse>()
    fun shipmentOrderTrack(access_token: String, _id: String) {
        disposable = api.shipmentOrderTrack(
            access_token = access_token, _id =_id,
        ).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                shipmentOrderTrackResponse.value = it
            }, {
                error.value = it
            }) }


    val tamaraPaymentResponse = MutableLiveData<TamaraPaymentResponse>()
    fun tamaraPaymentSucessApi(access_token: String, order_id: String) {
        disposable = api.tamaraPaymentSucess(
            access_token = access_token, order_id =order_id ,
        ).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                tamaraPaymentResponse.value = it
            }, {
                error.value = it
            })
    }

    val categoryListTestResponse = MutableLiveData<categoryListRespnse>()
    fun categoryListTestApi(access_token: String, language: String) {
        disposable = api.category_listTest(
            access_token = access_token, language =language
        ).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                categoryListTestResponse.value = it
            }, {
                error.value = it
            })
    }
    val stateListResponse = MutableLiveData<CityListResponse>()
    fun stateListTestApi(access_token: String) {
        disposable = api.stateList(
            access_token = access_token
        ).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                stateListResponse.value = it
            }, {
                error.value = it
            })
    }

    val deleteAccResponse = MutableLiveData<DeleteAccountResponse>()
fun deleteAccount(access_token: String) {
        disposable = api.deleteAccount(
            access_token = access_token
        ).subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .doOnSubscribe {
                progress.value = true
            }.doOnTerminate {
                progress.value = false
            }.subscribe({
                deleteAccResponse.value = it
            }, {
                error.value = it
            })
    }

}