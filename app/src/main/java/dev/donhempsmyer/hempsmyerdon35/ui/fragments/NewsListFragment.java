package dev.donhempsmyer.hempsmyerdon35.ui.fragments;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.ListFragment;
import java.util.concurrent.Executors;
import dev.donhempsmyer.hempsmyerdon35.R;
import dev.donhempsmyer.hempsmyerdon35.helpers.AppContract;
import dev.donhempsmyer.hempsmyerdon35.models.Article;
import dev.donhempsmyer.hempsmyerdon35.receivers.UiReceiver;
import dev.donhempsmyer.hempsmyerdon35.ui.adapters.NewsListAdapter;
import dev.donhempsmyer.hempsmyerdon35.utilities.FileUtility;

public class NewsListFragment extends ListFragment {
    private NewsListAdapter adapter;

    private final UiReceiver uiReceiver = new UiReceiver() {
        @Override
        protected void onEvent(Intent intent) {
            if (AppContract.UiActions.SAVE_COMPLETED.equals(intent.getAction())) {
                loadAsync();
            }
        }
    };

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        adapter = new NewsListAdapter(requireContext());
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        setListAdapter(adapter);
        setEmptyText(getString(R.string.no_saved_articles_yet));
        loadAsync();
    }

    @Override
    public void onResume() {
        super.onResume();
        IntentFilter filter = new IntentFilter(AppContract.UiActions.SAVE_COMPLETED);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            requireContext().registerReceiver(uiReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            requireContext().registerReceiver(uiReceiver, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            requireContext().registerReceiver(uiReceiver, filter);
        }
        loadAsync();
    }

    @Override
    public void onStop() {
        requireContext().unregisterReceiver(uiReceiver);
        super.onStop();
    }

    @Override
    public void onListItemClick(@NonNull ListView l, @NonNull View v, int position, long id) {
        Article article = adapter.getItem(position);
        if (article != null && article.getWebUrl() != null) {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(article.getWebUrl())));
        }
    }

    private void loadAsync() {
        Executors.newSingleThreadExecutor().execute(() -> {
            try {
                final var list = FileUtility.readSaved(requireContext());
                if (isAdded()) {
                    requireActivity().runOnUiThread(() -> adapter.setItems(list));
                }
            } catch (Exception ignored) {}
        });
    }
}
