package com.sugerplus.webservice


import com.sugerplus.request.SubcategoryRequest
import com.sugerplus.response.BannerResponse
import com.sugerplus.response.BaseReponse2
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.response.CommonRes
import com.sugerplus.response.ProductDetails
import com.sugerplus.response.SubcategoriesDetails
import com.sugerplus.response.UserDetails
import com.sugerplus.util.AppConstant
import io.reactivex.Observable
import retrofit2.http.Body

import retrofit2.http.GET
import retrofit2.http.POST


interface ApiInterface {

    @GET(AppConstant.banner_list)
    fun banner_list(): Observable<BannerResponse>

    @GET(AppConstant.category_list)
    fun category_list(): Observable<CommonRes<CategoriesDetails>>

    @POST(AppConstant.sub_category_list)
    fun sub_category_list(
        @Body model: SubcategoryRequest
    ): Observable<CommonRes<SubcategoriesDetails>>


    @POST(AppConstant.product_list)
    fun getProductList(
        @Body params: HashMap<Any?, Any?>
    ): Observable<CommonRes<ProductDetails>>

    @POST(AppConstant.product_details)
    fun getProductDetails(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<ProductDetails>>

    @POST(AppConstant.signup)
    fun doSignup(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>

    @POST(AppConstant.login)
    fun doLogin(
        @Body params: HashMap<Any?, Any?>
    ): Observable<BaseReponse2<UserDetails>>



}




