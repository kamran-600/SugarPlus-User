package com.flupermegh.sugarplusapp.remote.usecase

import com.flupermegh.sugarplusapp.remote.api.SPlusApi
import com.flupermegh.sugarplusapp.remote.repository.HomeRepository
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import javax.inject.Inject

class FetchHomeRepositoryUseCase @Inject constructor(
    private val sPlusApi: SPlusApi
) : HomeRepository {
    override suspend fun getHomePageData(): HomePageResponse {
        return try {
            sPlusApi.getHomePageData()
        } catch (e: Exception) {
            HomePageResponse("${e.message}", null)
        }
    }
}