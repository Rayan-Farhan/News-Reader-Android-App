package com.example.newsreader.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsreader.data.model.Article
import com.example.newsreader.data.repository.NewsRepository
import kotlinx.coroutines.launch

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository()

    // FIX 1: Encapsulation
    // Use a private Mutable version and a public Immutable version
    private val _articles = MutableLiveData<List<Article>>()
    val articles: LiveData<List<Article>> = _articles

    fun loadNews() {
        viewModelScope.launch {
            // FIX 2: Error Handling
            // Network calls should always be inside try-catch to prevent crashes
            try {
                val data = repository.getNews()
                _articles.value = data
            } catch (e: Exception) {
                // If there's an error, we set an empty list so the app doesn't crash
                _articles.value = emptyList()
                e.printStackTrace()
            }
        }
    }
}