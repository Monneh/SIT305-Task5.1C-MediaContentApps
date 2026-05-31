package com.example.mediacontentapps;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class DetailFragment extends Fragment {
    private static final String ARG_STORY_ID = "story_id";
    private NewsItem selectedItem;

    public static DetailFragment newInstance(String storyId) {
        DetailFragment fragment = new DetailFragment();
        Bundle args = new Bundle();
        args.putString(ARG_STORY_ID, storyId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        String storyId = requireArguments().getString(ARG_STORY_ID);
        selectedItem = NewsData.getNewsById(storyId);

        Button btnBack = view.findViewById(R.id.btnBack);
        ImageView imgDetail = view.findViewById(R.id.imgDetail);
        TextView txtTitle = view.findViewById(R.id.txtTitle);
        TextView txtCategory = view.findViewById(R.id.txtCategory);
        TextView txtDescription = view.findViewById(R.id.txtDescription);
        Button btnBookmark = view.findViewById(R.id.btnBookmark);
        RecyclerView rvRelated = view.findViewById(R.id.rvRelated);
        TextView txtNoRelated = view.findViewById(R.id.txtNoRelated);

        if (selectedItem == null) {
            Toast.makeText(getContext(), "Story not found", Toast.LENGTH_SHORT).show();
            requireActivity().getSupportFragmentManager().popBackStack();
            return view;
        }

        imgDetail.setImageResource(selectedItem.getImageResId());
        txtTitle.setText(selectedItem.getTitle());
        txtCategory.setText(selectedItem.getCategory());
        txtDescription.setText(selectedItem.getDescription());
        updateBookmarkButton(btnBookmark);

        btnBack.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        btnBookmark.setOnClickListener(v -> toggleBookmark(btnBookmark));

        java.util.List<NewsItem> relatedStories = NewsData.getRelatedNews(selectedItem);
        txtNoRelated.setVisibility(relatedStories.isEmpty() ? View.VISIBLE : View.GONE);
        rvRelated.setVisibility(relatedStories.isEmpty() ? View.GONE : View.VISIBLE);

        NewsAdapter relatedAdapter = new NewsAdapter(relatedStories, false,
                item -> ((MainActivity) requireActivity()).openDetailFragment(item.getId()));
        rvRelated.setLayoutManager(new LinearLayoutManager(getContext()));
        rvRelated.setAdapter(relatedAdapter);
        return view;
    }

    private void toggleBookmark(Button btnBookmark) {
        if (BookmarkManager.isBookmarked(requireContext(), selectedItem.getId())) {
            BookmarkManager.removeBookmark(requireContext(), selectedItem.getId());
            Toast.makeText(getContext(), "Removed from bookmarks", Toast.LENGTH_SHORT).show();
        } else {
            if (BookmarkManager.saveBookmark(requireContext(), selectedItem.getId())) {
                Toast.makeText(getContext(), "Story saved to bookmarks", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Already bookmarked", Toast.LENGTH_SHORT).show();
            }
        }
        updateBookmarkButton(btnBookmark);
    }

    private void updateBookmarkButton(Button btnBookmark) {
        if (BookmarkManager.isBookmarked(requireContext(), selectedItem.getId())) {
            btnBookmark.setText("REMOVE BOOKMARK");
        } else {
            btnBookmark.setText("BOOKMARK");
        }
    }
}
