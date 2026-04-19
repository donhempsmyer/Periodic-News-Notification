package dev.donhempsmyer.hempsmyerdon35.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import dev.donhempsmyer.hempsmyerdon35.helpers.AppContract;
import dev.donhempsmyer.hempsmyerdon35.helpers.WorkScheduler;

public class SaveReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent == null) return;
        if (!AppContract.Actions.SAVE_FROM_NOTIF.equals(intent.getAction())) {
            return;
        }

        String title = intent.getStringExtra(AppContract.WorkKeys.TITLE);
        String url = intent.getStringExtra(AppContract.WorkKeys.URL);
        String thumb = intent.getStringExtra(AppContract.WorkKeys.THUMB);

        // Cancel the notification immediately so it can't be clicked twice
        androidx.core.app.NotificationManagerCompat.from(context)
                .cancel(AppContract.NotifId.DOWNLOAD);

        WorkScheduler.enqueueSave(
                context.getApplicationContext(),
                title,
                url,
                thumb
        );
    }
}
