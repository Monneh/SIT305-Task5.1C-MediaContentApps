# Media and Content Apps - SIT305 Task 5.1C

This Android project contains two mini applications built in one project using Single Activity Architecture.

## Apps Included

### 1. Sports News Feed App

The Sports News Feed App demonstrates RecyclerView, Fragments, dummy data, filtering, detail navigation, and local bookmarks.

Features:
- Single Activity Architecture using `MainActivity`
- Fragment-based navigation
- Horizontal RecyclerView for Top Stories
- Vertical RecyclerView for Latest News
- Category filter using a Spinner
- Detail screen with large image, title, category, description, and related stories
- Related stories filtered by sport category
- Bookmark and Remove Bookmark support
- Bookmarks saved locally using SharedPreferences
- Bookmarks Fragment showing saved stories

Main files:
- `HomeFragment.java`
- `DetailFragment.java`
- `BookmarksFragment.java`
- `NewsData.java`
- `NewsItem.java`
- `NewsAdapter.java`
- `BookmarkManager.java`

### 2. iStream App

The iStream App demonstrates user authentication, Room database storage, WebView YouTube playback, and user-specific playlist management.

Features:
- Login screen with username and password
- Sign up screen with full name, username, password, and confirm password
- User credentials stored in Room database
- Login validation using Room database
- YouTube URL input
- YouTube playback using WebView iframe embed
- Add to Playlist button
- My Playlist screen
- Playlist items saved per logged-in user
- Playlist items are clickable and open in the video player
- Logout support on Home and Playlist screens
- Invalid YouTube URL handling

Main files:
- `LoginFragment.java`
- `SignUpFragment.java`
- `IstreamHomeFragment.java`
- `VideoPlayerFragment.java`
- `PlaylistFragment.java`
- `PlaylistAdapter.java`
- `SessionManager.java`
- `YouTubeUtils.java`
- `AppDatabase.java`
- `User.java`
- `PlaylistItem.java`
- `UserDao.java`
- `PlaylistDao.java`

## Architecture

- Language: Java
- UI: XML layouts
- Architecture: Single Activity with Fragments
- Main Activity: `MainActivity.java`
- Local storage:
  - SharedPreferences for Sports bookmarks
  - Room database for iStream users and playlists

## How To Run

1. Open the project in Android Studio.
2. Let Gradle sync.
3. Run the app on an emulator or Android device.
4. The app starts on the Choose App screen.
5. Select either:
   - Sports News Feed
   - iStream App

## Notes

- All Sports News data is hardcoded dummy data.
- YouTube videos are played through a WebView iframe embed.
- Each iStream user's playlist is stored separately using their `userId`.
- The UI uses a simple black, white, and grey theme, with colored images for sports content.
