package com.rio.mynews;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;
import com.rio.mynews.Models.Article;
import com.squareup.picasso.Picasso;
import java.util.List;

public class NewsAdapter extends RecyclerView.Adapter<NewsAdapter.NewsViewHolder> {
    private Context context;
    private List<Article> articles;
    private SelectListener listener; // <-- VARIABEL BARU UNTUK LISTENER

    // --- CONSTRUCTOR DIUBAH ---
    public NewsAdapter(Context context, List<Article> articles, SelectListener listener) {
        this.context = context;
        this.articles = articles;
        this.listener = listener; // <-- INISIALISASI LISTENER
    }

    @NonNull
    @Override
    public NewsViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item, parent, false);
        return new NewsViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NewsViewHolder holder, int position) {
        Article article = articles.get(position);

        holder.text_title.setText(article.getTitle());
        holder.text_source.setText(article.getSource().getName());

        if (article.getUrlToImage() != null && !article.getUrlToImage().isEmpty()) {
            Picasso.get().load(article.getUrlToImage()).into(holder.img_headline);
        }

        // --- TAMBAHKAN ONCLICKLISTENER DI SINI ---
        holder.cardView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                listener.OnNewsClicked(articles.get(holder.getAdapterPosition()));
            }
        });
    }

    @Override
    public int getItemCount() {
        return articles.size();
    }

    // ViewHolder Class (pastikan ID cardView sudah benar)
    public static class NewsViewHolder extends RecyclerView.ViewHolder {
        TextView text_title, text_source;
        ImageView img_headline;
        CardView cardView; // <-- Pastikan ID ini ada di news_list_item.xml

        public NewsViewHolder(@NonNull View itemView) {
            super(itemView);
            text_title = itemView.findViewById(R.id.text_title);
            text_source = itemView.findViewById(R.id.text_source);
            img_headline = itemView.findViewById(R.id.img_headline);
            cardView = itemView.findViewById(R.id.main_container); // <-- GANTI ID SESUAI LAYOUT ANDA
        }
    }
}