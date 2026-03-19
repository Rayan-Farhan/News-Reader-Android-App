package com.example.newsreader.data.repository
// Import your Article model
import com.example.newsreader.data.model.Article
// Import your Retrofit instance
import com.example.newsreader.data.network.RetrofitInstance
class NewsRepository {

    suspend fun getNews(): List<Article> {

        return try {

            val response = RetrofitInstance.api.getTopNews(
                apiKey = "c2888f43f9ce431f9fbeeb85c76c9927"
            )

            response.articles

        } catch (e: Exception) {
            emptyList()
        }
    }
}