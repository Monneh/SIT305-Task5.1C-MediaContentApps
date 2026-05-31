package com.example.mediacontentapps.istream;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mediacontentapps.MainActivity;
import com.example.mediacontentapps.R;
import com.example.mediacontentapps.data.AppDatabase;
import com.example.mediacontentapps.data.PlaylistItem;

public class IstreamHomeFragment extends Fragment {
    private EditText edtYoutubeUrl;
    private TextView txtPlaylistStatus;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_istream_home, container, false);
        MainActivity activity = (MainActivity) requireActivity();
        if (activity.getLoggedInUserId() == -1) {
            Toast.makeText(getContext(), "Please login again", Toast.LENGTH_SHORT).show();
            activity.logout();
            return view;
        }

        TextView txtWelcome = view.findViewById(R.id.txtWelcome);
        edtYoutubeUrl = view.findViewById(R.id.edtYoutubeUrl);
        txtPlaylistStatus = view.findViewById(R.id.txtPlaylistStatus);
        Button btnBackToTasks = view.findViewById(R.id.btnBackToTasks);
        Button btnPlay = view.findViewById(R.id.btnPlay);
        Button btnAddPlaylist = view.findViewById(R.id.btnAddPlaylist);
        Button btnMyPlaylist = view.findViewById(R.id.btnMyPlaylist);
        Button btnLogout = view.findViewById(R.id.btnLogout);

        txtWelcome.setText("iStream");
        prepareKeyboard(edtYoutubeUrl);

        String selectedUrl = activity.consumeSelectedVideoUrl();
        if (!selectedUrl.isEmpty()) {
            edtYoutubeUrl.setText(selectedUrl);
        }

        btnBackToTasks.setOnClickListener(v -> activity.openTaskSelection());
        btnPlay.setOnClickListener(v -> openPlayer());
        btnAddPlaylist.setOnClickListener(v -> saveCurrentUrl(activity.getLoggedInUserId()));
        btnMyPlaylist.setOnClickListener(v -> activity.openPlaylist());
        btnLogout.setOnClickListener(v -> activity.logout());
        return view;
    }

    private void openPlayer() {
        String url = edtYoutubeUrl.getText().toString().trim();
        if (url.isEmpty()) {
            showStatus("Please enter a YouTube URL");
            return;
        }
        String videoId = YouTubeUtils.extractVideoId(url);
        if (videoId.isEmpty()) {
            showStatus("Enter a valid YouTube video URL");
            return;
        }
        String normalisedUrl = YouTubeUtils.normaliseUrl(url);
        edtYoutubeUrl.setText(normalisedUrl);
        ((MainActivity) requireActivity()).openVideoPlayer(normalisedUrl);
    }

    private void saveCurrentUrl(int userId) {
        String url = edtYoutubeUrl.getText().toString().trim();
        if (url.isEmpty()) {
            showStatus("Please enter a YouTube URL");
            return;
        }
        String videoId = YouTubeUtils.extractVideoId(url);
        if (videoId.isEmpty()) {
            showStatus("Enter a valid YouTube video URL");
            return;
        }
        if (userId == -1) {
            showStatus("Please login again");
            ((MainActivity) requireActivity()).logout();
            return;
        }
        String normalisedUrl = YouTubeUtils.normaliseUrl(url);
        if (AppDatabase.getInstance(requireContext()).playlistDao().checkDuplicate(userId, normalisedUrl) > 0) {
            showStatus("Video already in playlist");
            return;
        }
        AppDatabase.getInstance(requireContext()).playlistDao()
                .insertPlaylistItem(new PlaylistItem(userId, normalisedUrl, videoId, System.currentTimeMillis()));
        showStatus("Added to playlist");
    }

    private void showStatus(String message) {
        txtPlaylistStatus.setText(message);
        txtPlaylistStatus.setVisibility(View.VISIBLE);
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
    }

    private void prepareKeyboard(EditText editText) {
        editText.setEnabled(true);
        editText.setFocusable(true);
        editText.setFocusableInTouchMode(true);
        editText.setClickable(true);
        editText.setOnClickListener(v -> showKeyboard(editText));
        editText.setOnFocusChangeListener((v, hasFocus) -> {
            if (hasFocus) {
                showKeyboard(editText);
            }
        });
    }

    private void showKeyboard(EditText editText) {
        editText.postDelayed(() -> {
            editText.requestFocus();
            InputMethodManager imm = (InputMethodManager) requireContext()
                    .getSystemService(Context.INPUT_METHOD_SERVICE);
            if (imm != null) {
                imm.showSoftInput(editText, InputMethodManager.SHOW_IMPLICIT);
            }
        }, 100);
    }
}
