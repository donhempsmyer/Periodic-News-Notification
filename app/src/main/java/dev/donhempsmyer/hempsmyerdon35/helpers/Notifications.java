package dev.donhempsmyer.hempsmyerdon35.helpers;


import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;

import androidx.core.app.NotificationCompat;


import dev.donhempsmyer.hempsmyerdon35.R;
import dev.donhempsmyer.hempsmyerdon35.models.Article;

public final class Notifications {
    private Notifications() {}

    public static void ensureChannel(Context c) {
        if (Build.VERSION.SDK_INT >= 26) {
            NotificationManager systemNotificationManager = c.getSystemService(NotificationManager.class);
            NotificationChannel notificationChannel = new NotificationChannel(
                    AppContract.Channel.MAIN, "News Alert", NotificationManager.IMPORTANCE_DEFAULT);
            notificationChannel.setDescription("Notifications for random news picks");
            systemNotificationManager.createNotificationChannel(notificationChannel);
        }
    }

    private static NotificationCompat.Builder base(Context c) {
        return new NotificationCompat.Builder(c, AppContract.Channel.MAIN)
                .setSmallIcon(R.drawable.ic_notify)
                .setAutoCancel(true)
                .setPriority(NotificationCompat.PRIORITY_DEFAULT);
    }

    public static NotificationCompat.Builder collapsedBuilder(
            Context context, Article article,
            android.app.PendingIntent contentIntent,
            android.app.PendingIntent saveAction) {

        String title   = safe(article.getTitle());

        return base(context)
                .setContentTitle("Random News")
                .setContentText(title)
                .setContentIntent(contentIntent)
                .addAction(new NotificationCompat.Action(R.drawable.ic_save, "Save", saveAction));
    }

    public static NotificationCompat.Builder expandedBuilder(
            Context context, Article article,
            PendingIntent contentIntent,
            PendingIntent saveAction) {

        String thumb   = safe(article.getThumbnailUrl());

        NotificationCompat.Builder notificationBuilder = collapsedBuilder(context, article, contentIntent, saveAction);

        Bitmap big = null;
        if (!thumb.isEmpty()) {
            try {
                big = ImageLoader.get(context).load(thumb).resize(1200, 600).centerCrop().get();
            } catch (Exception ignored) {}
        }

        if (big != null) {
            notificationBuilder.setStyle(new NotificationCompat.BigPictureStyle()
                    .bigPicture(big));
        }
        return notificationBuilder;
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}
