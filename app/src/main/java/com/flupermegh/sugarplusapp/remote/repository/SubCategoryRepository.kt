package com.flupermegh.sugarplusapp.remote.repository

import com.flupermegh.sugarplusapp.remote.api.SPlusApi
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import com.flupermegh.sugarplusapp.remote.responses.SubCategoryResponse
import com.google.gson.JsonObject
import javax.inject.Inject

interface SubCategoryRepository {
    suspend fun getSubCategoryData(body: JsonObject): SubCategoryResponse
}
