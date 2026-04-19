package dev.donhempsmyer.hempsmyerdon35.helpers;

import android.content.Context;
import android.util.Log;

import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingPeriodicWorkPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.PeriodicWorkRequest;
import androidx.work.WorkManager;

import java.util.concurrent.TimeUnit;

import dev.donhempsmyer.hempsmyerdon35.workers.DownloadWorker;
import dev.donhempsmyer.hempsmyerdon35.workers.SaveWorker;

public class WorkScheduler {

    private WorkScheduler(){}
    private static final String TAG = "WorkScheduler";

    public static void scheduleUniqueDownload(Context c) {
        Log.i(TAG, "scheduleUniqueDownload() called");
        Constraints constraints = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build();

        Log.i(TAG, "scheduleUniqueDownload() constraints: " + constraints);


        PeriodicWorkRequest periodicWorkRequest = new PeriodicWorkRequest.Builder(
                DownloadWorker.class, 15, TimeUnit.MINUTES)
                .setConstraints(constraints)
                .addTag(AppContract.WorkTags.DOWNLOAD)
                .build();

        Log.i(TAG, "scheduleUniqueDownload() periodicWorkRequest: " + periodicWorkRequest);

        WorkManager.getInstance(c).enqueueUniquePeriodicWork(
                AppContract.WorkNames.DOWNLOAD_PERIODIC,
                ExistingPeriodicWorkPolicy.UPDATE,
                periodicWorkRequest
        );

        Log.i(TAG, "scheduleUniqueDownload() end");
    }


    //One-time workrequest
    public static void enqueueSave(Context context, String title, String url, String thumbUrl) {

        Log.i(TAG, "enqueueSave() called");

        Data inputData = new Data.Builder()
                .putString(AppContract.WorkKeys.TITLE, title)
                .putString(AppContract.WorkKeys.URL, url)
                .putString(AppContract.WorkKeys.THUMB, thumbUrl)
                .build();

        Log.i(TAG, "enqueueSave() inputData: " + inputData);


        OneTimeWorkRequest oneTimeWorkRequest = new OneTimeWorkRequest.Builder(SaveWorker.class)
                .setInputData(inputData)
                .addTag(AppContract.WorkTags.SAVE)
                .build();

        Log.i(TAG, "enqueueSave() oneTimeWorkRequest: " + oneTimeWorkRequest);

        WorkManager.getInstance(context).enqueue(oneTimeWorkRequest);

        Log.i(TAG, "enqueueSave() end");
    }


    //testing and debugging one-time work request
    public static void runDownloadNow(Context c) {
        Constraints cons = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build();

        OneTimeWorkRequest req = new OneTimeWorkRequest.Builder(DownloadWorker.class)
                .setConstraints(cons)
                .setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)
                .addTag(AppContract.WorkTags.DOWNLOAD)
                .build();

        WorkManager.getInstance(c).enqueueUniqueWork(
                AppContract.WorkNames.DOWNLOAD_NOW,
                ExistingWorkPolicy.REPLACE,
                req
        );
    }
}
