package com.example.mediacontentapps.istream;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.mediacontentapps.MainActivity;
import com.example.mediacontentapps.R;
import com.example.mediacontentapps.data.AppDatabase;
import com.example.mediacontentapps.data.PlaylistItem;

public class VideoPlayerFragment extends Fragment {
    private static final String ARG_VIDEO_URL = "video_url";
    private String normalisedUrl;
    private String videoId;
    private TextView txtPlayerStatus;

    public static VideoPlayerFragment newInstance(String videoUrl) {
        VideoPlayerFragment fragment = new VideoPlayerFragment();
        Bundle args = new Bundle();
        args.putString(ARG_VIDEO_URL, videoUrl);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_video_player, container, false);
        MainActivity activity = (MainActivity) requireActivity();
        if (activity.getLoggedInUserId() == -1) {
            Toast.makeText(getContext(), "Please login again", Toast.LENGTH_SHORT).show();
            activity.logout();
            return view;
        }

        Button btnBack = view.findViewById(R.id.btnBack);
        WebView webVideoPlayer = view.findViewById(R.id.webVideoPlayer);
        TextView txtVideoUrl = view.findViewById(R.id.txtVideoUrl);
        Button btnAddPlaylist = view.findViewById(R.id.btnAddPlaylist);
        txtPlayerStatus = view.findViewById(R.id.txtPlayerStatus);

        String videoUrl = requireArguments().getString(ARG_VIDEO_URL, "");
        videoId = YouTubeUtils.extractVideoId(videoUrl);
        normalisedUrl = YouTubeUtils.normaliseUrl(videoUrl);

        if (videoId.isEmpty()) {
            showStatus("Enter a valid YouTube video URL");
            webVideoPlayer.setVisibility(View.GONE);
        } else {
            txtVideoUrl.setText(normalisedUrl);
            WebSettings settings = webVideoPlayer.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setMediaPlaybackRequiresUserGesture(true);
            settings.setLoadWithOverviewMode(true);
            settings.setUseWideViewPort(true);
            webVideoPlayer.setWebChromeClient(new WebChromeClient());
            webVideoPlayer.setWebViewClient(new WebViewClient());
            webVideoPlayer.setLayerType(View.LAYER_TYPE_HARDWARE, null);
            webVideoPlayer.setFocusable(true);
            webVideoPlayer.setFocusableInTouchMode(true);
            webVideoPlayer.requestFocus();
            webVideoPlayer.loadDataWithBaseURL("https://www.youtube.com/",
                    YouTubeUtils.buildPlayerHtml(videoId), "text/html", "UTF-8", null);
        }

        btnBack.setOnClickListener(v -> requireActivity().getSupportFragmentManager().popBackStack());
        btnAddPlaylist.setOnClickListener(v -> saveVideo(activity.getLoggedInUserId()));
        return view;
    }

    private void saveVideo(int userId) {
        if (videoId == null || videoId.isEmpty()) {
            showStatus("Enter a valid YouTube video URL");
            return;
        }
        if (AppDatabase.getInstance(requireContext()).playlistDao().checkDuplicate(userId, normalisedUrl) > 0) {
            showStatus("Video already in playlist");
            return;
        }
        AppDatabase.getInstance(requireContext()).playlistDao()
                .insertPlaylistItem(new PlaylistItem(userId, normalisedUrl, videoId, System.currentTimeMillis()));
        showStatus("Added to playlist");
    }

    private void showStatus(String message) {
        txtPlayerStatus.setText(message);
        txtPlayerStatus.setVisibility(View.VISIBLE);
        Toast.makeText(getContext(), message, Toast.LENGTH_SHORT).show();
    }
}
