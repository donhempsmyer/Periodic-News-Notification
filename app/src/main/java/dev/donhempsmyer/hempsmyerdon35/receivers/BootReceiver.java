package dev.donhempsmyer.hempsmyerdon35.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

import dev.donhempsmyer.hempsmyerdon35.helpers.WorkScheduler;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        String action = (intent != null) ? intent.getAction() : null;
        if (Intent.ACTION_BOOT_COMPLETED.equals(action)
                || Intent.ACTION_MY_PACKAGE_REPLACED.equals(action)) {
            WorkScheduler.scheduleUniqueDownload(context.getApplicationContext());
        }
    }
}