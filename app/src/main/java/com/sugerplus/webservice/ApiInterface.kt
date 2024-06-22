package com.sugerplus.webservice


import com.sugerplus.model.PlaceOrderModel
import com.sugerplus.request.RequestPayment
import com.sugerplus.request.checkout_url
import com.sugerplus.request.subSubCategoryRequest
import com.sugerplus.request.tamaraPaymentGatewayRequest
import com.sugerplus.response.*
import com.sugerplus.util.AppConstant
import io.reactivex.Observable
import okhttp3.MultipartBody
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.Field
import retrofit2.http.FormUrlEncoded
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part


interface ApiInterface {
    @POST(AppConstant.signup)
    fun doSignup(
        @Body params: HashMap<Any?, Any?>,
        @Header("language") language: String,
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.login)
    fun doLogin(
        @Body params: HashMap<Any?, Any?>,
        @Header("language") language: String,
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.forgot_password)
    fun forgotPassword(
        @Body params: HashMap<Any?, Any?>,
        @Header("language") language: String,
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.update_profile)
    fun doUpdate(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>

    @GET(AppConstant.profile)
    fun getProfile(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<BaseReponse2<UserDetails>>

    @Multipart
    @POST(AppConstant.upload_image)
    fun uploadImage(
        @Header("access_token") access_token: String,
        @Part upload_file: MultipartBody.Part,
    ): Observable<BaseReponse2<String>>

    @GET(AppConstant.home_page)
    fun homePage(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<BaseReponse2<HomePageRes>>

    @GET(AppConstant.category_list)
    fun category_list(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<CommonRes<SubcategoriesDetails>>

    @POST(AppConstant.sub_category_list)
    fun sub_category_list(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<CommonRes<SubcategoriesDetails>>


    @POST(AppConstant.product_list)
    fun getProductList(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<CommonRes<ProductDetails>>

    @POST(AppConstant.product_details)
    fun getProductDetails(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<ProductDetails>>

    @POST(AppConstant.add_favorites_product)
    fun addRemoveFavorite(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddRemoveFavoriteRes>>


    @GET(AppConstant.favorites_product_list)
    fun favoriteList(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<CommonRes<ProductDetails>>

    @POST(AppConstant.search)
    fun search(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<ProductData>>

    @GET(AppConstant.resent_search_list)
    fun searchList(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<CommonRes<RecentSearch>>

    @GET(AppConstant.clear_resent_search)
    fun searchClear(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<clearResponse>

    @POST(AppConstant.delete_resent_search)
    fun searchDelete(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<RecentSearch>>


    @POST(AppConstant.notify_product)
    fun notifyProduct(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<RecentSearch>>


    @POST(AppConstant.cart)
    fun getCart(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<CartRes>>

    @POST(AppConstant.buy_now)
    fun getBuyNow(
        @Header("access_token") access_token: String? = null,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<CartRes>>

    @POST(AppConstant.add_to_cart)
    fun addToCart(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddToCartData>>

    @POST(AppConstant.increase_cart_Item)
    fun incrementCartItem(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddRemoveCartRes>>

    @POST(AppConstant.decrease_cart_Item)
    fun decreaseCartItem(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddRemoveCartRes>>

    @POST(AppConstant.clear_cart)
    fun deleteCartItem(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddRemoveCartRes>>

    @POST(AppConstant.add_address)
    fun addAddress(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddressData>>

    @GET(AppConstant.get_address)
    fun getAddress(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<CommonRes<AddressData>>

    @POST(AppConstant.edit_address)
    fun editAddress(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddressData>>

    @POST(AppConstant.delete_address)
    fun deleteAddress(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddressData>>


    @POST(AppConstant.make_address_primary)
    fun makePrimary(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddressData>>

    @POST(AppConstant.promocode_list)
    fun getCoupon(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<CommonRes<CouponData>>

    @POST(AppConstant.place_order)
    fun placeOrder(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: PlaceOrderModel,
    ): Observable<BaseReponse2<PlaceOrderRes>>

    @POST(AppConstant.place_order_buy_now)
    fun placeOrderBuyNow(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: PlaceOrderModel,
    ): Observable<BaseReponse2<PlaceOrderRes>>


    @POST(AppConstant.confirm_order)
    fun confirmOrder(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body request: RequestPayment,
    ): Observable<ResponsePayment>

    @POST(AppConstant.order_list)
    fun orderHistory(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<CommonRes<OrderHistoryData>>

    @POST(AppConstant.cancle_order)
    fun cancelOrder(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<BaseReponse2<CancelData>>

    @POST(AppConstant.cancle_order)
    fun getReview(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<ResponsePayment>

    @POST(AppConstant.give_rating)
    fun giveRating(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<BaseReponse2<OrderHistoryData>>

    @POST(AppConstant.generate_invoice)
    fun generateInvoice(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<BaseReponse2<InvoiceRes>>

    @POST(AppConstant.apply_coupon)
    fun applyPromocode(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body params: HashMap<Any?, Any?>,
    ): Observable<BaseReponse2<CouponData>>

    @FormUrlEncoded
    @POST(AppConstant.changePassword)
    fun changePassword(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Field("current_password") current_password: String,
        @Field("new_password") new_password: String
    ): Observable<ChangePasswordResponse>

    @FormUrlEncoded
    @POST(AppConstant.submitContact_Us)
    fun submitContact(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Field("full_name") full_name: String,
        @Field("email") email: String,
        @Field("contact_number") contact_number: String,
        @Field("message") message: String
    ): Observable<SubmitContact_UsResponse>

    @GET(AppConstant.faqList)
    fun faq(@Header("language") language: String): Observable<FaqResponse>

    @FormUrlEncoded
    @POST(AppConstant.socialSingUp)
    fun socialLogin(
        @Header("language") language: String,
        @Field("social_id") social_id: String,
        @Field("social_type") social_type: String,
        @Field("device_token") device_token: String,
        @Field("device_type") device_type: String,
        @Field("full_name") full_name: String,
        @Field("email") email: String,
        @Field("first_name") first_name: String,
        @Field("last_name") last_name: String,
        @Field("profile_image") profile_image: String
    ): Observable<SocialLoginResponse>

    @GET(AppConstant.notificationList)
    fun notificationList(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<NotificationListResponse>

    @GET(AppConstant.markAllReadNotification)
    fun markAllReadNotification(
        @Header("access_token") access_token: String,
        @Header("language") language: String
    ): Observable<MarkAllReadNotificationResponse>

    @FormUrlEncoded
    @POST(AppConstant.readNotification)
    fun readNotification(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Field("_id") _id: String
    ): Observable<ReadMarkResponse>

    @GET(AppConstant.clearAllNotification)
    fun clearAllNotification(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<ClearAllNotificationResponse>

    @FormUrlEncoded
    @POST(AppConstant.cmsSetting)
    fun contactUS(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Field("status") status: String
    ): Observable<ContactUsResponse>

    @FormUrlEncoded
    @POST(AppConstant.cmsSetting)
    fun privacyPolicy(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Field("status") status: String
    ): Observable<ResponsePrivacy>

    @POST(AppConstant.subsubCategorylist)
    fun subsubCategory(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
        @Body request: subSubCategoryRequest
    ): Observable<subsubCategoryResponse>

    @POST("https://api-sandbox.tamara.co/checkout")
    fun checkout(
        @Body request: checkout_url
    ): Observable<checkout_urlResponse>

    @GET(AppConstant.notificationSendForAdmin)
    fun notificationSendAdmin(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<NotificationAdminForChatResponse>

    @FormUrlEncoded
    @POST(AppConstant.changeLanguage)
    fun changeLanguage(
        @Header("access_token") access_token: String,
        @Field("language") language: String
    ): Observable<changeLanguageResponse>

    @POST(AppConstant.getTamaraPaymentGateway)
    fun getTamaraPaymentGateway(
        @Header("access_token") access_token: String,
        @Body request: tamaraPaymentGatewayRequest
    ): Observable<TamaraPaymentGatewayResponse>

    @FormUrlEncoded
    @POST(AppConstant.shipmentOrderTrack)
    fun shipmentOrderTrack(
        @Header("access_token") access_token: String,
        @Field("_id") _id: String
    ): Observable<shipmentOrderTrackResponse>

    @FormUrlEncoded
    @POST(AppConstant.tamaraPaymentSucess)
    fun tamaraPaymentSucess(
        @Header("access_token") access_token: String,
        @Field("order_id") order_id: String
    ): Observable<TamaraPaymentResponse>

    @GET(AppConstant.category_list)
    fun category_listTest(
        @Header("access_token") access_token: String,
        @Header("language") language: String,
    ): Observable<categoryListRespnse>


    @GET(AppConstant.stateListAPi)
    fun stateList(
        @Header("access_token")access_token:String
    ):Observable<CityListResponse>

    @DELETE(AppConstant.delete)
    fun deleteAccount(
        @Header("access_token")access_token:String
    ):Observable<DeleteAccountResponse>

}




