package com.example.mediacontentapps;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {
    public interface OnNewsClickListener {
        void onNewsClick(NewsItem newsItem);
    }

    private List<NewsItem> newsList;
    private final boolean isCardLayout;
    private final OnNewsClickListener listener;

    public NewsAdapter(List<NewsItem> newsList, boolean isCardLayout, OnNewsClickListener listener) {
        this.newsList = newsList;
        this.isCardLayout = isCardLayout;
        this.listener = listener;
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        int layoutId = isCardLayout ? R.layout.item_news_card : R.layout.item_news_list;
        View view = LayoutInflater.from(parent.getContext()).inflate(layoutId, parent, false);
        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        NewsItem item = newsList.get(position);
        holder.imgNews.setImageResource(item.getImageResId());
        holder.txtTitle.setText(item.getTitle());
        holder.txtCategory.setText(item.getCategory());
        holder.itemView.setOnClickListener(v -> listener.onNewsClick(item));
    }

    @Override
    public int getItemCount() {
        return newsList.size();
    }

    public void updateNews(List<NewsItem> updatedNews) {
        newsList = updatedNews;
        notifyDataSetChanged();
    }

    static class NewsViewHolder extends RecyclerView.ViewHolder {
        ImageView imgNews;
        TextView txtTitle;
        TextView txtCategory;

        NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            imgNews = itemView.findViewById(R.id.imgNews);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtCategory = itemView.findViewById(R.id.txtCategory);
        }
    }
}
