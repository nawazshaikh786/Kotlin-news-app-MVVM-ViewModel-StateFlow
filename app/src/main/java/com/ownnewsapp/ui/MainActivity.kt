package com.ownnewsapp.ui

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ownnewsapp.R
import com.ownnewsapp.data.network.Retrofitclient
import com.ownnewsapp.ui.adapter.NewsAdapter
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var NewsAdapter: NewsAdapter
    private lateinit var rvNews: RecyclerView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        rvNews = findViewById(R.id.recyclerview)
        rvNews.layoutManager = LinearLayoutManager(this)
        NewsAdapter = NewsAdapter()
        rvNews.adapter = NewsAdapter
        FetchNews()

    }

    private fun FetchNews() {
        lifecycleScope.launch {
            try {
                val response = Retrofitclient.api.getTopHeadline()

                Log.d("News_Api","Status ${response.status}")
                Log.d("News Api","Count ${response.totalResults}")

               /* response.articles.take(5).forEach {article ->
                    Log.d("Article",article.title)

                }*/

                NewsAdapter.UpdateArticles(response.articles)
            }catch (e: Exception){
                Log.d("error",e.message.toString())
            }
        }
    }
}