package com.example.mediacontentapps;

import android.os.Bundle;
import android.view.WindowManager;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity {
    private int loggedInUserId = -1;
    private String loggedInName = "";
    private String selectedVideoUrl = "";
    private String sportsFilter = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setSoftInputMode(
                WindowManager.LayoutParams.SOFT_INPUT_ADJUST_PAN
                        | WindowManager.LayoutParams.SOFT_INPUT_STATE_VISIBLE);
        setContentView(R.layout.activity_main);
        if (savedInstanceState == null) {
            openTaskSelection();
        }
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                Fragment current = getSupportFragmentManager().findFragmentById(R.id.fragmentContainer);
                if (current instanceof TaskSelectionFragment) {
                    finish();
                } else if (getSupportFragmentManager().getBackStackEntryCount() > 0) {
                    getSupportFragmentManager().popBackStack();
                } else {
                    openTaskSelection();
                }
            }
        });
    }

    public void showFragment(Fragment fragment, boolean addToBackStack) {
        androidx.fragment.app.FragmentTransaction transaction = getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment);
        if (addToBackStack) {
            transaction.addToBackStack(null);
        }
        transaction.commit();
    }

    public void openDetailFragment(String storyId) {
        showFragment(DetailFragment.newInstance(storyId), true);
    }

    public void openBookmarksFragment() {
        showFragment(new BookmarksFragment(), true);
    }

    public void openTaskSelection() {
        getSupportFragmentManager().popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
        showFragment(new TaskSelectionFragment(), false);
    }

    public void openSportsHome() {
        showFragment(new HomeFragment(), true);
    }

    public void openIStreamLogin() {
        showFragment(new com.example.mediacontentapps.istream.LoginFragment(), true);
    }

    public void openSportsDetail(NewsItem item) {
        openDetailFragment(item.getId());
    }

    public void openBookmarks() {
        openBookmarksFragment();
    }

    public void showSportsHome() {
        openSportsHome();
    }

    public void showSportsDetail(int storyId) {
        openDetailFragment(String.valueOf(storyId));
    }

    public void showBookmarks() {
        openBookmarksFragment();
    }

    public void setSportsFilter(String category) {
        sportsFilter = "All Sports".equals(category) ? "" : category;
    }

    public String getSportsFilter() {
        return sportsFilter;
    }

    public void showSignup() {
        showFragment(new com.example.mediacontentapps.istream.SignUpFragment(), true);
    }

    public void showIstreamLogin() {
        openIStreamLogin();
    }

    public void loginUser(int userId, String name) {
        loggedInUserId = userId;
        loggedInName = name;
        com.example.mediacontentapps.istream.SessionManager.saveLogin(this, userId, name);
        showFragment(new com.example.mediacontentapps.istream.IstreamHomeFragment(), false);
    }

    public void logout() {
        loggedInUserId = -1;
        loggedInName = "";
        selectedVideoUrl = "";
        com.example.mediacontentapps.istream.SessionManager.clearSession(this);
        getSupportFragmentManager().popBackStack(null, androidx.fragment.app.FragmentManager.POP_BACK_STACK_INCLUSIVE);
        showFragment(new com.example.mediacontentapps.istream.LoginFragment(), false);
    }

    public int getLoggedInUserId() {
        if (loggedInUserId == -1) {
            loggedInUserId = com.example.mediacontentapps.istream.SessionManager.getUserId(this);
        }
        return loggedInUserId;
    }

    public String getLoggedInName() {
        if (loggedInName.isEmpty()) {
            loggedInName = com.example.mediacontentapps.istream.SessionManager.getFullName(this);
        }
        return loggedInName;
    }

    public void openPlaylist() {
        showFragment(new com.example.mediacontentapps.istream.PlaylistFragment(), true);
    }

    public void playFromPlaylist(String url) {
        selectedVideoUrl = url;
        showFragment(new com.example.mediacontentapps.istream.IstreamHomeFragment(), false);
    }

    public void openVideoPlayer(String url) {
        showFragment(com.example.mediacontentapps.istream.VideoPlayerFragment.newInstance(url), true);
    }

    public String consumeSelectedVideoUrl() {
        String url = selectedVideoUrl;
        selectedVideoUrl = "";
        return url;
    }
}
