package dev.donhempsmyer.hempsmyerdon35.workers;

import android.content.Context;
import android.content.Intent;

import androidx.annotation.NonNull;
import androidx.work.Worker;
import androidx.work.WorkerParameters;

import dev.donhempsmyer.hempsmyerdon35.helpers.AppContract;
import dev.donhempsmyer.hempsmyerdon35.models.Article;
import dev.donhempsmyer.hempsmyerdon35.utilities.FileUtility;

public class SaveWorker extends Worker {
    public SaveWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters){ super(context,workerParameters); }

    @NonNull @Override public Result doWork() {
        try {
            Article article = new Article();

            //getting data from inputData
            article.setTitle(getInputData().getString(AppContract.WorkKeys.TITLE));
            article.setWebUrl(getInputData().getString(AppContract.WorkKeys.URL));
            article.setThumbnailUrl(getInputData().getString(AppContract.WorkKeys.THUMB));

            //saving article to list
            FileUtility.appendSaved(getApplicationContext(), article);

            //broadcasting ui intent
            Intent uiIntent = new Intent(AppContract.UiActions.SAVE_COMPLETED)
                    .setPackage(getApplicationContext().getPackageName());
            getApplicationContext().sendBroadcast(uiIntent);


            return Result.success();
        } catch (Exception e) {
            return Result.retry();
        }
    }
}
