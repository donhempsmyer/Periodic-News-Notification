package dev.donhempsmyer.hempsmyerdon35.receivers;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public abstract class UiReceiver extends BroadcastReceiver {
    @Override
    public final void onReceive(Context context, Intent intent) {
        onEvent(intent);
    }
    protected abstract void onEvent(Intent intent);
}