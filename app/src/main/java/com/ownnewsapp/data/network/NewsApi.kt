package com.ownnewsapp.data.network

import com.ownnewsapp.data.model.NewsResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("v2/top-headlines")
    suspend fun getTopHeadline(
        @Query("country")
        countrycode: String = "us",
        @Query("page")
        pageNumber: Int = 1,
        @Query("apiKey")
        apiKey: String = "8da353a02acb4880b59e5ae49c10088a"
    ): NewsResponse


}