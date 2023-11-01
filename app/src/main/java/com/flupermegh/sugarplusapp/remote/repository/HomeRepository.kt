package com.flupermegh.sugarplusapp.remote.repository

import com.flupermegh.sugarplusapp.remote.api.SPlusApi
import com.flupermegh.sugarplusapp.remote.responses.HomePageResponse
import javax.inject.Inject

interface HomeRepository {
    suspend fun getHomePageData(): HomePageResponse
}
