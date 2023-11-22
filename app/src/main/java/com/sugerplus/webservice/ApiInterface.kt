package com.sugerplus.webservice


import com.sugerplus.response.AddRemoveFavoriteRes
import com.sugerplus.response.BannerResponse
import com.sugerplus.response.BaseReponse2
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.response.CommonRes
import com.sugerplus.response.ProductData
import com.sugerplus.response.ProductDetails
import com.sugerplus.response.RecentSearch
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.UserDetails
import com.sugerplus.util.AppConstant
import io.reactivex.Observable
import retrofit2.http.Body

import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST


interface ApiInterface {
    @POST(AppConstant.signup)
    fun doSignup(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.login)
    fun doLogin(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.forgot_password)
    fun forgotPassword(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.update_profile)
    fun doUpdate(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>

    @GET(AppConstant.banner_list)
    fun banner_list(
        @Header("access_token") access_token:String,
    ): Observable<BannerResponse>

    @GET(AppConstant.category_list)
    fun category_list(
        @Header("access_token") access_token:String,
    ): Observable<CommonRes<CategoriesDetails>>

    @POST(AppConstant.sub_category_list)
    fun sub_category_list(
        @Header("access_token") access_token:String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<CommonRes<SubcategoriesDetails>>


    @POST(AppConstant.product_list)
    fun getProductList(
        @Header("access_token") access_token:String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<CommonRes<ProductDetails>>

    @POST(AppConstant.product_details)
    fun getProductDetails(
        @Header("access_token") access_token:String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<ProductDetails>>

    @POST(AppConstant.add_favorites_product)
    fun addRemoveFavorite(
        @Header("access_token") access_token:String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<AddRemoveFavoriteRes>>


    @GET(AppConstant.favorites_product_list)
    fun favoriteList(
        @Header("access_token") access_token:String,
    ): Observable<CommonRes<ProductDetails>>

    @POST(AppConstant.search)
    fun search(
        @Header("access_token") access_token:String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<ProductData>>

    @GET(AppConstant.resent_search_list)
    fun searchList(
        @Header("access_token") access_token:String,
    ): Observable<CommonRes<RecentSearch>>

    @GET(AppConstant.clear_resent_search)
    fun searchClear(
        @Header("access_token") access_token:String,
    ): Observable<CommonRes<RecentSearch>>

    @POST(AppConstant.delete_resent_search)
    fun searchDelete(
        @Header("access_token") access_token:String,
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<RecentSearch>>


}




