package com.flupermegh.sugarplusapp.remote.api

import com.flupermegh.sugarplusapp.remote.EndPoints
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import com.flupermegh.sugarplusapp.remote.responses.SubCategoryResponse
import com.google.gson.JsonObject
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface SPlusApi {

    @GET(EndPoints.GET_HOME_PAGE_DATA)
    suspend fun getHomePageData(): HomePageResponse

    @POST(EndPoints.GET_SUB_CATEGORY_DATA)
    suspend fun getSubCategoryData(
        @Body body: JsonObject,
    ): SubCategoryResponse
}