package dev.donhempsmyer.hempsmyerdon35.utilities;

import android.util.Log;
import org.apache.commons.io.IOUtils;
import org.json.JSONArray;
import org.json.JSONObject;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import dev.donhempsmyer.hempsmyerdon35.helpers.AppContract;
import dev.donhempsmyer.hempsmyerdon35.models.Article;

public final class RedditJsonParser {
    public static final String TAG = "RedditJsonParser";
    private static final String DEFAULT_ICON = "https://www.redditstatic.com/desktop2x/img/favicon/android-icon-192x192.png";

    private RedditJsonParser() {}

    public static List<Article> parseJson(String json) throws Exception {
        List<Article> output = new ArrayList<>();
        JSONObject root = new JSONObject(json);
        JSONArray children = root.getJSONObject("data").getJSONArray("children");

        for (int i = 0; i < children.length(); i++) {
            JSONObject data = children.getJSONObject(i).getJSONObject("data");
            Article article = new Article();
            article.setTitle(data.optString("title"));
            
            String permalink = data.optString("permalink", "");
            article.setWebUrl(permalink.isEmpty() ? "" : "https://www.reddit.com" + permalink);
            article.setThumbnailUrl(extractImageUrl(data));

            output.add(article);
        }
        return output;
    }

    private static String extractImageUrl(JSONObject data) {
        String url = "";

        // 1. Try Preview (High Res)
        JSONObject preview = data.optJSONObject("preview");
        if (preview != null) {
            JSONArray images = preview.optJSONArray("images");
            if (images != null && images.length() > 0) {
                url = images.optJSONObject(0).optJSONObject("source").optString("url");
            }
        }

        // 2. Try OEmbed/Thumbnail fallback
        if (url.isEmpty()) {
            JSONObject media = data.optJSONObject("media");
            if (media != null) {
                JSONObject oembed = media.optJSONObject("oembed");
                if (oembed != null) {
                    url = oembed.optString("thumbnail_url");
                }
            }
            if (url.isEmpty()) {
                url = data.optString("thumbnail");
            }
        }

        // Cleanup: Fix Reddit's HTML escaping and force HTTPS
        if (url.startsWith("http")) {
            url = url.replace("&amp;", "&").replace("http://", "https://");
        } else {
            url = DEFAULT_ICON;
        }

        return url;
    }

    public static Article pickRandom(List<Article> savedArticles) throws Exception {
        String json = IOUtils.toString(new URL(AppContract.API_URL), StandardCharsets.UTF_8);
        List<Article> candidates = parseJson(json);
        
        Collections.shuffle(candidates);

        for (Article candidate : candidates) {
            boolean isDup = false;
            for (Article saved : savedArticles) {
                if (Objects.equals(saved.getTitle(), candidate.getTitle())) {
                    isDup = true;
                    break;
                }
            }
            if (!isDup) return candidate;
        }
        return null;
    }
}
