package dev.donhempsmyer.hempsmyerdon35.utilities;

import android.content.Context;
import android.util.AtomicFile;
import android.util.Log;

import androidx.annotation.NonNull;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import dev.donhempsmyer.hempsmyerdon35.helpers.AppContract;
import dev.donhempsmyer.hempsmyerdon35.models.Article;

public class FileUtility {
    public static final String TAG = "FileUtility";

    //arbitrary limit on number of articles you can save.
    public static final int MAX_ITEMS = 200;

    public static synchronized List<Article> readSaved(Context context) {
        Log.i(TAG, "readSaved() called");

        //check if file exists. If not, return empty list.
        File queriedFile = new File(context.getFilesDir(), AppContract.Files.ARTICLES_JSON);
        if (!queriedFile.exists()) {
            Log.i(TAG, "readSaved() queriedFile does not exist");
            return new ArrayList<>();
        }
        //buffered reader to read file.
        try (BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(queriedFile), StandardCharsets.UTF_8))) {
            Log.i(TAG, "readSaved() bufferedReader: " + bufferedReader);
            StringBuilder stringBuilder = new StringBuilder();
            String line;

            //appending to string builder.
            while ((line = bufferedReader.readLine()) != null) {
                stringBuilder.append(line);
            }
            String builtString = stringBuilder.toString().trim();
            if (builtString.isEmpty()) {
                Log.i(TAG, "readSaved() builtString is empty");
                return new ArrayList<>();
            }
            List<Article> outputList;

            //parsing built string via getArticles()
            outputList = getArticles(builtString);
            return outputList;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @NonNull
    private static List<Article> getArticles(String builtString) throws JSONException {
        Log.i(TAG, "getArticles() called, parsing builtString");
        JSONArray jsonArray = new JSONArray(builtString);
        List<Article> parsedList = new ArrayList<>(jsonArray.length());
        for (int i = 0; i < jsonArray.length(); i++) {
            JSONObject jsonObject = jsonArray.getJSONObject(i);
            Article article = new Article();
            article.setTitle(jsonObject.optString("title"));
            article.setThumbnailUrl(jsonObject.optString("thumbnailUrl"));
            article.setWebUrl(jsonObject.optString("url"));
            parsedList.add(article);
        }
        Log.i(TAG, "getArticles() parsedList: " + parsedList.size() + " articles");
        return parsedList;
    }

    public static synchronized void appendSaved(Context context, Article article) throws Exception{
        Log.i(TAG, "appendSaved() called");

        List<Article> articleList = readSaved(context);

        //duplication protection is in RedditJsonParser class

        Article copy = new Article();
        Log.i(TAG, "Copy made for appending data");
        copy.setTitle(article.getTitle());
        copy.setThumbnailUrl(article.getThumbnailUrl());
        copy.setWebUrl(article.getWebUrl());
        articleList.add(0, copy);
        if (articleList.size() > MAX_ITEMS) {
            Log.i(TAG, "List too long, trimming to " + MAX_ITEMS + " articles");
            articleList = articleList.subList(0, MAX_ITEMS);
        }
        JSONArray jsonArray = new JSONArray();
        for (Article a : articleList) {
            JSONObject jsonObject = new JSONObject();
            try {
                jsonObject.put("title", a.getTitle());
                jsonObject.put("thumbnailUrl", a.getThumbnailUrl());
                jsonObject.put("url", a.getWebUrl());
                jsonArray.put(jsonObject);
                Log.i(TAG, "JsonObject added to JSONArray");
            } catch (Exception ignoreException) {
                Log.d(TAG, "appendSaved() Failed to add JsonObject to JSONArray");
            }
        }

        File fileToSave = new File(context.getFilesDir(), AppContract.Files.ARTICLES_JSON);
        AtomicFile atomicFile = new AtomicFile(fileToSave);
        FileOutputStream fileOutputStream = null;
        Log.i(TAG, "Attempting Atomic file save");
        try {
            fileOutputStream = atomicFile.startWrite();
            try (OutputStreamWriter outputStreamWriter = new OutputStreamWriter(fileOutputStream, StandardCharsets.UTF_8)) {
                outputStreamWriter.write(jsonArray.toString());
                outputStreamWriter.flush();
            }
            atomicFile.finishWrite(fileOutputStream);
            Log.i(TAG, "Atomic file save successful");
        } catch (IOException exception) {
            Log.d(TAG, "appendSaved() Failed to write to file");
            if (fileOutputStream != null){
                atomicFile.failWrite(fileOutputStream);
                Log.d(TAG, "atomicFile.failWrite()");
                throw exception;
            }
        }
    }
}


