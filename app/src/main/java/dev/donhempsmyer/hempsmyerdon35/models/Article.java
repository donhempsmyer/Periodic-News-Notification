package dev.donhempsmyer.hempsmyerdon35.models;

import android.util.Log;

public class Article {
    public static final String TAG = "Article";
    private String title;
    private String thumbnailUrl;
    private String webUrl;


    public Article() {
        Log.i(TAG, "Article() constructor");
    }


    public void setTitle(String _title) {
        Log.i(TAG, "setTitle(): " + _title);
        title = _title;
    }

    public void setThumbnailUrl(String _url) {
        Log.i(TAG, "setThumbnailUrl(): " + _url);
        thumbnailUrl = _url;
    }



    public String getTitle() {
        Log.i(TAG, "getTitle(): " + title);
        return title;
    }

    public String getThumbnailUrl() {
        Log.i(TAG, "getThumbnailUrl(): " + thumbnailUrl);
        return thumbnailUrl;
    }

    public void setWebUrl(String _webUrl) {
        Log.i(TAG, "setWebUrl(): " + _webUrl);
        webUrl = _webUrl;
    }


    public String getWebUrl() {
        Log.i(TAG, "getWebUrl(): " + webUrl);
        return webUrl;
    }
}
