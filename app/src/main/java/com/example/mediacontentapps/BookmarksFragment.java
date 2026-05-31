package com.example.mediacontentapps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Set;

public class BookmarksFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_bookmarks, container, false);

        Button btnBack = view.findViewById(R.id.btnBack);
        TextView btnBottomHome = view.findViewById(R.id.btnBottomHome);
        TextView txtEmpty = view.findViewById(R.id.txtEmpty);
        RecyclerView rvBookmarks = view.findViewById(R.id.rvBookmarks);

        ArrayList<NewsItem> bookmarkedStories = new ArrayList<>();
        Set<String> bookmarkedIds = BookmarkManager.getBookmarkedIds(requireContext());
        for (String id : bookmarkedIds) {
            NewsItem item = NewsData.getNewsById(id);
            if (item != null) {
                bookmarkedStories.add(item);
            }
        }

        if (bookmarkedStories.isEmpty()) {
            txtEmpty.setVisibility(View.VISIBLE);
            rvBookmarks.setVisibility(View.GONE);
        } else {
            txtEmpty.setVisibility(View.GONE);
            rvBookmarks.setVisibility(View.VISIBLE);
        }

        NewsAdapter adapter = new NewsAdapter(bookmarkedStories, false,
                item -> ((MainActivity) requireActivity()).openDetailFragment(item.getId()));
        rvBookmarks.setLayoutManager(new LinearLayoutManager(getContext()));
        rvBookmarks.setAdapter(adapter);
        btnBack.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        btnBottomHome.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        return view;
    }
}
