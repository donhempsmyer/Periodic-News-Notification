package dev.donhempsmyer.hempsmyerdon35.helpers;

import android.content.Context;
import com.squareup.picasso.OkHttp3Downloader;
import com.squareup.picasso.Picasso;
import okhttp3.OkHttpClient;
import okhttp3.Request;

public class ImageLoader {
    private static Picasso picasso;

    public static Picasso get(Context context) {
        if (picasso == null) {
            synchronized (ImageLoader.class) {
                if (picasso == null) {
                    OkHttpClient client = new OkHttpClient.Builder()
                            .addInterceptor(chain -> {
                                Request newRequest = chain.request().newBuilder()
                                        .header("User-Agent", "android:dev.donhempsmyer.hempsmyerdon35:v1.0 (by /u/your_reddit_username)")
                                        .build();
                                return chain.proceed(newRequest);
                            })
                            .build();

                    picasso = new Picasso.Builder(context.getApplicationContext())
                            .downloader(new OkHttp3Downloader(client))
                            .build();
                }
            }
        }
        return picasso;
    }
}
