package com.sugerplus.webservice



import com.sugerplus.request.SubcategoryRequest
import com.sugerplus.response.BannerResponse
import com.sugerplus.response.CategoryListResponse
import com.sugerplus.response.SubcategoryResponse
import com.sugerplus.util.AppConstant
import io.reactivex.Observable
import retrofit2.http.Body

import retrofit2.http.GET
import retrofit2.http.POST


interface ApiInterface {

    @GET(AppConstant.banner_list)
    fun banner_list()
            : Observable<BannerResponse>

    @GET(AppConstant.category_list)
    fun category_list()
            : Observable<CategoryListResponse>

    @POST(AppConstant.sub_category_list)
    fun sub_category_list(
        @Body model: SubcategoryRequest
    ): Observable<SubcategoryResponse>


}




