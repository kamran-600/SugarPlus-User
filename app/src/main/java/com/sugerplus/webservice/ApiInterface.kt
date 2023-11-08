package com.sugerplus.webservice


import com.sugerplus.request.SubcategoryRequest
import com.sugerplus.response.BannerResponse
import com.sugerplus.response.CategoriesDetails
import com.sugerplus.response.CommonRes
import com.sugerplus.response.ProductDetails
import com.sugerplus.response.SubcategoriesDetails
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

}




