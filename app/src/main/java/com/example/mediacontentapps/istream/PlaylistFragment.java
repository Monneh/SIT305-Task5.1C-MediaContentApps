package com.example.mediacontentapps.istream;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mediacontentapps.MainActivity;
import com.example.mediacontentapps.R;
import com.example.mediacontentapps.data.AppDatabase;
import com.example.mediacontentapps.data.PlaylistItem;

import java.util.List;

public class PlaylistFragment extends Fragment {
    private List<PlaylistItem> playlistItems;
    private PlaylistAdapter adapter;
    private RecyclerView rvPlaylist;
    private TextView txtEmptyPlaylist;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_playlist, container, false);
        MainActivity activity = (MainActivity) requireActivity();
        if (activity.getLoggedInUserId() == -1) {
            Toast.makeText(getContext(), "Please login again", Toast.LENGTH_SHORT).show();
            activity.logout();
            return view;
        }
        Button btnBack = view.findViewById(R.id.btnBack);
        Button btnLogout = view.findViewById(R.id.btnLogout);
        txtEmptyPlaylist = view.findViewById(R.id.txtEmptyPlaylist);
        rvPlaylist = view.findViewById(R.id.rvPlaylist);

        btnBack.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        btnLogout.setOnClickListener(v -> activity.logout());

        loadPlaylist(activity.getLoggedInUserId());
        return view;
    }

    private void loadPlaylist(int userId) {
        playlistItems = AppDatabase.getInstance(requireContext()).playlistDao().getPlaylistForUser(userId);
        txtEmptyPlaylist.setVisibility(playlistItems.isEmpty() ? View.VISIBLE : View.GONE);
        rvPlaylist.setVisibility(playlistItems.isEmpty() ? View.GONE : View.VISIBLE);

        adapter = new PlaylistAdapter(playlistItems,
                item -> {
                    if (YouTubeUtils.isValidYouTubeUrl(item.videoUrl)) {
                        ((MainActivity) requireActivity()).openVideoPlayer(item.videoUrl);
                    } else {
                        Toast.makeText(getContext(), "Enter a valid YouTube video URL", Toast.LENGTH_SHORT).show();
                    }
                },
                item -> {
                    AppDatabase.getInstance(requireContext()).playlistDao().deletePlaylistItem(item.id);
                    loadPlaylist(((MainActivity) requireActivity()).getLoggedInUserId());
                });
        rvPlaylist.setLayoutManager(new LinearLayoutManager(getContext()));
        rvPlaylist.setAdapter(adapter);
    }
}
