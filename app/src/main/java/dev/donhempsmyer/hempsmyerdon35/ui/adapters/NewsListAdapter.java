package dev.donhempsmyer.hempsmyerdon35.ui.adapters;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;


import com.squareup.picasso.Picasso;

import java.util.ArrayList;
import java.util.List;

import dev.donhempsmyer.hempsmyerdon35.R;
import dev.donhempsmyer.hempsmyerdon35.helpers.ImageLoader;
import dev.donhempsmyer.hempsmyerdon35.models.Article;

public class NewsListAdapter extends BaseAdapter {

    public static final String TAG = "NewsListAdapter";
    private final LayoutInflater inflater;
    private final List<Article> articles = new ArrayList<>();


    public NewsListAdapter(Context context) {
        this.inflater = LayoutInflater.from(context);
    }

    public void setItems(List<Article> articleList) {
        articles.clear();
        Log.i(TAG, "setItems() List cleared");
        if (articleList != null) {
            articles.addAll(articleList);
        }
        Log.i(TAG, "setItems(): " + (articleList != null ? articleList.size() : 0) + " articles");
        notifyDataSetChanged();
    }



    @Override
    public int getCount() {
        return articles.size();
    }

    @Override
    public Article getItem(int position) {
        return articles.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Log.i(TAG, "getView()");
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.row_article, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Article article = getItem(position);
        holder.title.setText(article.getTitle());

        String thumbnailUrl = article.getThumbnailUrl();

        Log.i(TAG, "getView() thumbnailUrl: " + thumbnailUrl);

        if (thumbnailUrl != null && !thumbnailUrl.isEmpty()) {

            Log.i(TAG, "getView() loading image: " + thumbnailUrl);

            ImageLoader.get(convertView.getContext())
                    .load(thumbnailUrl)
                    .placeholder(R.drawable.ic_placeholder)
                    .error(R.drawable.ic_placeholder)
                    .fit()
                    .centerCrop()
                    .noFade()
                    .into(holder.thumbnail);
        } else {
            Log.i(TAG, "getView() no image url");
            holder.thumbnail.setImageResource(R.drawable.ic_placeholder);
        }

        return convertView;
    }

    static class ViewHolder {
        final TextView title;
        final ImageView thumbnail;

        public ViewHolder(View view) {
            title = view.findViewById(R.id.title);
            thumbnail = view.findViewById(R.id.thumbnail);
        }
    }
}
