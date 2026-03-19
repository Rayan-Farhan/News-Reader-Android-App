package com.example.newsreader.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load // This is essential for the .load() function to work
import com.example.newsreader.data.model.Article // Verify this path matches your Article class
import com.example.newsreader.databinding.ItemArticleBinding

class NewsAdapter(
    private val articles: List<Article>
) : RecyclerView.Adapter<NewsAdapter.NewsViewHolder>() {

    // ViewHolder class using ViewBinding
    inner class NewsViewHolder(val binding: ItemArticleBinding)
        : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NewsViewHolder {
        val binding = ItemArticleBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return NewsViewHolder(binding)
    }

    override fun getItemCount() = articles.size

    override fun onBindViewHolder(holder: NewsViewHolder, position: Int) {
        val article = articles[position]

        // Set the text
        holder.binding.articleTitle.text = article.title

        // Load the image using Coil extension
        holder.binding.articleImage.load(article.urlToImage) {
            crossfade(true)
            // Optional: placeholder(R.drawable.loading_img)
        }
    }
}