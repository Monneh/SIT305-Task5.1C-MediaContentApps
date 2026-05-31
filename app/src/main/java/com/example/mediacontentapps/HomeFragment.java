package com.example.mediacontentapps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class HomeFragment extends Fragment {
    private NewsAdapter featuredAdapter;
    private NewsAdapter latestAdapter;
    private Spinner spinnerCategory;
    private RecyclerView rvFeatured;
    private RecyclerView rvLatest;
    private TextView txtNoNews;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        View btnBackToTasks = view.findViewById(R.id.btnBackToTasks);
        spinnerCategory = view.findViewById(R.id.spinnerCategory);
        Button btnApplyFilter = view.findViewById(R.id.btnApplyFilter);
        Button btnBookmarks = view.findViewById(R.id.btnBookmarks);
        rvFeatured = view.findViewById(R.id.rvFeatured);
        rvLatest = view.findViewById(R.id.rvLatest);
        txtNoNews = view.findViewById(R.id.txtNoNews);

        String[] categories = {"All", "Cricket", "Football", "Basketball", "Tennis", "Rugby", "Formula 1"};
        ArrayAdapter<String> categoryAdapter = new ArrayAdapter<>(
                requireContext(), android.R.layout.simple_spinner_item, categories);
        categoryAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCategory.setAdapter(categoryAdapter);

        featuredAdapter = new NewsAdapter(NewsData.getFeaturedNews("All"), true,
                item -> ((MainActivity) requireActivity()).openDetailFragment(item.getId()));
        latestAdapter = new NewsAdapter(NewsData.getLatestNews("All"), false,
                item -> ((MainActivity) requireActivity()).openDetailFragment(item.getId()));

        rvFeatured.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        rvFeatured.setAdapter(featuredAdapter);
        rvLatest.setLayoutManager(new LinearLayoutManager(getContext()));
        rvLatest.setAdapter(latestAdapter);
        updateEmptyState(NewsData.getFeaturedNews("All").size(), NewsData.getLatestNews("All").size());

        btnBackToTasks.setOnClickListener(v -> ((MainActivity) requireActivity()).openTaskSelection());
        btnApplyFilter.setOnClickListener(v -> filterNews());
        btnBookmarks.setOnClickListener(v -> ((MainActivity) requireActivity()).openBookmarksFragment());
        return view;
    }

    private void filterNews() {
        String selectedCategory = spinnerCategory.getSelectedItem().toString();
        java.util.List<NewsItem> featuredNews = NewsData.getFeaturedNews(selectedCategory);
        java.util.List<NewsItem> latestNews = NewsData.getLatestNews(selectedCategory);
        featuredAdapter.updateNews(featuredNews);
        latestAdapter.updateNews(latestNews);
        updateEmptyState(featuredNews.size(), latestNews.size());
        Toast.makeText(getContext(), "Showing: " + selectedCategory, Toast.LENGTH_SHORT).show();
    }

    private void updateEmptyState(int featuredCount, int latestCount) {
        boolean noNews = featuredCount == 0 && latestCount == 0;
        txtNoNews.setVisibility(noNews ? View.VISIBLE : View.GONE);
        rvFeatured.setVisibility(noNews ? View.GONE : View.VISIBLE);
        rvLatest.setVisibility(noNews ? View.GONE : View.VISIBLE);
    }
}
