package com.flupermegh.sugarplusapp.remote.usecase

import com.flupermegh.sugarplusapp.remote.api.SPlusApi
import com.flupermegh.sugarplusapp.remote.repository.HomeRepository
import com.flupermegh.sugarplusapp.remote.repository.SubCategoryRepository
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import com.flupermegh.sugarplusapp.remote.responses.SubCategoryResponse
import com.google.gson.JsonObject
import javax.inject.Inject

class FetchSubCategoryUseCase @Inject constructor(
    private val sPlusApi: SPlusApi
) : SubCategoryRepository {
    override suspend fun getSubCategoryData(
        body: JsonObject
    ): SubCategoryResponse {
        return try {
            sPlusApi.getSubCategoryData(body)
        } catch (e: Exception) {
            SubCategoryResponse("${e.message}", null)
        }
    }
}