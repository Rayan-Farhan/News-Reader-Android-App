package com.example.newsreader

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity // Ensure this is exactly like this
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.newsreader.databinding.ActivityMainBinding

// Check if these match your folder structure.
// If these show red, try removing ".ui.viewmodel" or ".ui.adapter"
import com.example.newsreader.ui.viewmodel.NewsViewModel
import com.example.newsreader.ui.adapter.NewsAdapter

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    // If 'by viewModels()' is red, ensure 'androidx.activity:activity-ktx' is in build.gradle
    private val viewModel: NewsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Initialize ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup RecyclerView
        binding.newsRecycler.layoutManager = LinearLayoutManager(this)

        // Observe the LiveData
        viewModel.articles.observe(this) { articles ->
            if (articles != null) {
                binding.newsRecycler.adapter = NewsAdapter(articles)
            }
        }

        // Fetch data
        viewModel.loadNews()
    }
}