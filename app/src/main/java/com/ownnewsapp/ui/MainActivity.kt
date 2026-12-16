package com.ownnewsapp.ui

import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.View.GONE
import android.view.View.VISIBLE
import android.widget.ProgressBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.ownnewsapp.R
import com.ownnewsapp.data.network.Retrofitclient
import com.ownnewsapp.ui.adapter.NewsAdapter
import com.ownnewsapp.viewmodel.NewsUiState
import com.ownnewsapp.viewmodel.NewsViewModel
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {
    private lateinit var newsAdapter: NewsAdapter
    private lateinit var rvNews: RecyclerView
    private lateinit var newsViewModel: NewsViewModel
    private lateinit var progressBar: ProgressBar
    private lateinit var Msg: TextView
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        progressBar = findViewById(R.id.progressBar)
        Msg = findViewById(R.id.tvMessage)
        rvNews = findViewById(R.id.recyclerview)
        rvNews.layoutManager = LinearLayoutManager(this)
        newsAdapter = NewsAdapter()
        rvNews.adapter = newsAdapter
        newsViewModel = ViewModelProvider(this)[NewsViewModel::class.java]
        observeUiState()
        newsViewModel.fetchNews()
       // FetchNews()

    }

    private fun observeUiState() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED){
                newsViewModel.uiState.collect { state ->
                    when (state) {
                        is NewsUiState.Loading ->{
                            progressBar.visibility = View.VISIBLE
                            Msg.visibility = View.GONE
                            rvNews.visibility = GONE
                        }
                        is NewsUiState.Success -> {
                            progressBar.visibility = View.GONE
                            Msg.visibility = View.GONE
                            rvNews.visibility = VISIBLE
                            newsAdapter.UpdateArticles(state.articles)
                        }
                        is NewsUiState.Error -> {
                            progressBar.visibility = View.GONE
                            Msg.visibility = View.VISIBLE
                            rvNews.visibility = GONE
                        }
                    }
                }
            }
        }
    }

    private fun FetchNews() {
      //  val progressBar = findViewById<ProgressBar>(R.id.progressBar)
    //    val msg = findViewById<TextView>(R.id.tvMessage)
        progressBar.visibility = VISIBLE
        lifecycleScope.launch {
            try {
                val response = Retrofitclient.api.getTopHeadline()

                Log.d("News_Api","Status ${response.status}")
                Log.d("News Api","Count ${response.totalResults}")

               /* response.articles.take(5).forEach {article ->
                    Log.d("Article",article.title)

                }*/
                if (response.articles.isEmpty()){
                    rvNews.visibility = GONE
                    Msg.text = "No news articles available."
                    Msg.visibility = VISIBLE
                }else{
                    newsAdapter.UpdateArticles(response.articles)
                    rvNews.visibility = View.VISIBLE

                }


            }catch (e: Exception){
                Log.d("error",e.message.toString())
                rvNews.visibility = View.GONE
                Msg.text = "Unable to load news. Please check your internet connection."
                Msg.visibility = View.VISIBLE
            }finally {
                progressBar.visibility = GONE
            }
        }
    }
}