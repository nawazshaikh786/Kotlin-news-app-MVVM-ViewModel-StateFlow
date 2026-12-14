package com.ownnewsapp.ui.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.ownnewsapp.R
import com.ownnewsapp.data.model.Article

class NewsAdapter: RecyclerView.Adapter<NewsAdapter.NewsViewholder>() {

    private val article = mutableListOf<Article>()
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): NewsViewholder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_news,parent,false)
        return NewsViewholder(view)
    }

    override fun onBindViewHolder(
        holder: NewsViewholder,
        position: Int
    ) {
        holder.title.text  = article.get(position).title
        holder.desc.text = article.get(position).description
        Glide.with(holder.itemView)
            .load(article.get(position).urlToImage)
            .placeholder(android.R.color.darker_gray)
            .error(android.R.color.darker_gray)
            .centerCrop()
            .into(holder.ivNewsImage)
    }

    override fun getItemCount(): Int {
        return article.size
    }
    fun UpdateArticles(newsArticle: List<Article>){
        article.clear()
        article.addAll(newsArticle)
        notifyDataSetChanged()
    }

    class NewsViewholder(itemView: View): RecyclerView.ViewHolder(itemView) {
        val title = itemView.findViewById<TextView>(R.id.tvTitle)
        val desc = itemView.findViewById<TextView>(R.id.tvDescription)
        val ivNewsImage: ImageView =
            itemView.findViewById(R.id.ivNewsImage)
    }
}