package com.example.mediacontentapps;

import java.util.ArrayList;
import java.util.List;

public class NewsData {
    public static List<NewsItem> getAllNews() {
        List<NewsItem> news = new ArrayList<>();
        news.add(new NewsItem("1", "Cricket Team Wins Final Over Thriller", "Cricket",
                "A powerful batting finish helped the team chase the target in the final over. The match stayed close until the last six balls.",
                R.drawable.img_cricket, true));
        news.add(new NewsItem("2", "Football Club Signs New Star Striker", "Football",
                "The club announced a new striker before the weekend match. Supporters are excited to see the player join the starting team.",
                R.drawable.img_football, true));
        news.add(new NewsItem("3", "Basketball Guard Scores Season High", "Basketball",
                "The guard scored a season high and helped the team take control in the fourth quarter.",
                R.drawable.img_basketball, true));
        news.add(new NewsItem("4", "Tennis Champion Returns After Injury", "Tennis",
                "The champion returned to the court after a long injury break and won in straight sets.",
                R.drawable.img_tennis, false));
        news.add(new NewsItem("5", "Rugby Side Prepares For Big Rivalry Match", "Rugby",
                "The coach said defence and discipline will be the key focus before the rivalry game.",
                R.drawable.img_rugby, false));
        news.add(new NewsItem("6", "Formula 1 Driver Takes Pole Position", "Formula 1",
                "A fast qualifying lap placed the driver on pole for Sunday's race after a tight session.",
                R.drawable.img_formula1, false));
        news.add(new NewsItem("7", "Cricket Bowler Takes Five Wickets", "Cricket",
                "The bowler used swing and pace to take five wickets and put the opposition under pressure.",
                R.drawable.img_cricket, false));
        news.add(new NewsItem("8", "Football Team Announces Young Captain", "Football",
                "A young midfielder has been named captain after a strong season of leadership and consistent play.",
                R.drawable.img_football, false));
        news.add(new NewsItem("9", "Basketball Rookie Wins Monthly Award", "Basketball",
                "The rookie impressed with scoring, passing and strong defence across the month.",
                R.drawable.img_basketball, false));
        news.add(new NewsItem("10", "Tennis Doubles Pair Reaches Semi Final", "Tennis",
                "The doubles pair won a close tie-break to reach the semi final of the tournament.",
                R.drawable.img_tennis, false));
        news.add(new NewsItem("11", "Suryavanshi Shows Next Gen Promise In IPL", "Cricket",
                "Young batter Suryavanshi has become one of the most exciting names to watch after a fearless IPL performance. His clean hitting, confidence and calm approach at the crease suggest he could be part of cricket's next generation.",
                R.drawable.img_suryavanshi, false));
        news.add(new NewsItem("12", "Verstappen Retirement Talk Grows Around F1 Future", "Formula 1",
                "Max Verstappen has again been linked with questions about his long-term Formula 1 future. Reports around the paddock suggest the champion is weighing his motivation, future regulations and racing priorities before deciding what comes next.",
                R.drawable.img_formula1, false));
        news.add(new NewsItem("13", "Oscar Piastri Builds Momentum With McLaren", "Formula 1",
                "Oscar Piastri continues to show why he is one of Formula 1's brightest young drivers. His calm race craft, qualifying pace and growing confidence with McLaren have made him a key name to watch this season.",
                R.drawable.img_formula1, false));
        news.add(new NewsItem("14", "Carlos Alcaraz Targets Strong Return On Tour", "Tennis",
                "Carlos Alcaraz remains one of tennis' biggest attractions as fans follow his form, fitness and rivalry with the top players on tour. His aggressive shot-making and movement keep him among the favourites whenever he is fully fit.",
                R.drawable.img_tennis, false));
        return news;
    }

    public static NewsItem getNewsById(String storyId) {
        for (NewsItem item : getAllNews()) {
            if (item.getId().equals(storyId)) {
                return item;
            }
        }
        return null;
    }

    public static List<NewsItem> getFeaturedNews(String category) {
        List<NewsItem> result = new ArrayList<>();
        for (NewsItem item : getAllNews()) {
            if (item.isFeatured() && matchesCategory(item, category)) {
                result.add(item);
            }
        }
        return result;
    }

    public static List<NewsItem> getLatestNews(String category) {
        List<NewsItem> result = new ArrayList<>();
        for (NewsItem item : getAllNews()) {
            if (!item.isFeatured() && matchesCategory(item, category)) {
                result.add(item);
            }
        }
        return result;
    }

    public static List<NewsItem> getRelatedNews(NewsItem selectedItem) {
        List<NewsItem> result = new ArrayList<>();
        for (NewsItem item : getAllNews()) {
            if (!item.getId().equals(selectedItem.getId())
                    && item.getCategory().equals(selectedItem.getCategory())) {
                result.add(item);
            }
        }
        return result;
    }

    private static boolean matchesCategory(NewsItem item, String category) {
        return category.equalsIgnoreCase("All")
                || item.getCategory().toLowerCase().contains(category.toLowerCase());
    }
}
