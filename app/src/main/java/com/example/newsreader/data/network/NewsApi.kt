package com.example.newsreader.data.network

import com.example.newsreader.data.model.NewsResponse // Import your model
import retrofit2.http.GET
import retrofit2.http.Query
interface NewsApi {

    @GET("v2/top-headlines")
    suspend fun getTopNews(
        @Query("country") country: String = "us",
        @Query("apiKey") apiKey: String = "c2888f43f9ce431f9fbeeb85c76c9927"
    ): NewsResponse
}