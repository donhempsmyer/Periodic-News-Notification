package dev.donhempsmyer.hempsmyerdon35.ui.activities;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

import dev.donhempsmyer.hempsmyerdon35.R;
import dev.donhempsmyer.hempsmyerdon35.helpers.Notifications;
import dev.donhempsmyer.hempsmyerdon35.helpers.WorkScheduler;
import dev.donhempsmyer.hempsmyerdon35.ui.fragments.NewsListFragment;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityResultLauncher<String> launcher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), isGranted -> {
                    if (isGranted) {
                        WorkScheduler.runDownloadNow(getApplicationContext());
                    }
                });
                launcher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        }

        Notifications.ensureChannel(this);
        WorkScheduler.scheduleUniqueDownload(this);

        Log.i(TAG, "onCreate() Notification channel made, periodic work scheduled");


//---------------------------------------------------------------------------------------------//
        //TODO: delete this when done testing.
        WorkScheduler.runDownloadNow(getApplicationContext());
//---------------------------------------------------------------------------------------------//


        if (savedInstanceState == null) {

            getSupportFragmentManager().beginTransaction()
                    .add(R.id.fragment_container, new NewsListFragment())
                    .commit();
        }
    }
}