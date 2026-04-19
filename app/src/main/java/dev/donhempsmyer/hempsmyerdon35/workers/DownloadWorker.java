package dev.donhempsmyer.hempsmyerdon35.workers;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import java.util.List;
import dev.donhempsmyer.hempsmyerdon35.helpers.AppContract;
import dev.donhempsmyer.hempsmyerdon35.helpers.Notifications;
import dev.donhempsmyer.hempsmyerdon35.models.Article;
import dev.donhempsmyer.hempsmyerdon35.receivers.SaveReceiver;
import dev.donhempsmyer.hempsmyerdon35.utilities.FileUtility;
import dev.donhempsmyer.hempsmyerdon35.utilities.RedditJsonParser;

public class DownloadWorker extends Worker {

    public DownloadWorker(@NonNull Context context, @NonNull WorkerParameters workerParams) {
        super(context, workerParams);
    }

    @NonNull
    @Override
    public Result doWork() {
        try {
            Context context = getApplicationContext();
            Notifications.ensureChannel(context);

            List<Article> savedList = FileUtility.readSaved(context);
            Article article = RedditJsonParser.pickRandom(savedList);

            if (article == null) return Result.success();

            // Open in browser intent
            Intent viewIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(article.getWebUrl()));
            PendingIntent viewPending = PendingIntent.getActivity(context, AppContract.ReqCode.OPEN_VIEW, viewIntent, getFlags());

            // Save via receiver intent
            Intent saveIntent = new Intent(context, SaveReceiver.class)
                    .setAction(AppContract.Actions.SAVE_FROM_NOTIF)
                    .putExtra(AppContract.WorkKeys.TITLE, article.getTitle())
                    .putExtra(AppContract.WorkKeys.URL, article.getWebUrl())
                    .putExtra(AppContract.WorkKeys.THUMB, article.getThumbnailUrl());

            PendingIntent savePending = PendingIntent.getBroadcast(context, AppContract.ReqCode.SAVE, saveIntent, getFlags());

            NotificationCompat.Builder builder = Notifications.expandedBuilder(context, article, viewPending, savePending);
            NotificationManagerCompat.from(context).notify(AppContract.NotifId.DOWNLOAD, builder.build());

            return Result.success();
        } catch (Exception e) {
            return Result.retry();
        }
    }

    private int getFlags() {
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE : PendingIntent.FLAG_UPDATE_CURRENT;
    }
}
