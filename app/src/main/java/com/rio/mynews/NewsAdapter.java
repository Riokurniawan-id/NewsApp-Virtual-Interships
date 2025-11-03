package com.rio.mynews;
import android.content.Context;  import android.view.LayoutInflater;  import android.view.View; import android.view.ViewGroup;  import android.widget.ImageView;  import android.widget.TextView;  import androidx.annotation. NonNull;  import androidx.cardview.widget. CardView;  import androidx.recyclerview. widget. RecyclerView;  import com.rio.mynews.Models. Article;
import com.rio.mynews.R;
import com.squareup.picasso. Picasso;

import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter< NewsAdapter. NewsViewHolder>  { private Context context; private List<Article> articles;
    public NewsAdapter(Context context, List<Article> articles) {
        this.context = context;
        this.articles = articles;
    }
    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        return new NewsViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        final Article article = articles.get(position);

        holder.text_title.setText(article.getTitle());
        holder.text_source.setText(article.getSource().getName());

        if (article.getUrlToImage() != null && !article.getUrlToImage().isEmpty()) {
            Picasso.get()
                    .load(article.getUrlToImage())
                    .placeholder(R.drawable.ic_launcher_background)
                    .error(R.drawable.ic_launcher_background)
                    .into(holder.img_headline);
        }
    }
    @Override
    public int getItemCount() {
        return articles.size();
    }

    public static class NewsViewHolder extends RecyclerView.ViewHolder {
        TextView text_title, text_source;
        ImageView img_headline;
        CardView main_container;
        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            text_title = itemView.findViewById(R.id.text_title);
            text_source = itemView.findViewById(R.id.text_source);
            img_headline = itemView.findViewById(R.id.img_headline);
            main_container = itemView.findViewById(R.id.main_container);
        }
    }
}