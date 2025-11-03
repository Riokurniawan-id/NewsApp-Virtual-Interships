package com.rio.mynews;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar; // Import Toolbar

import android.os.Bundle;
import android.view.View; // Import View
import android.widget.ImageView;
import android.widget.TextView;
import com.rio.mynews.Models.Article;
import com.squareup.picasso.Picasso;

public class DetailsActivity extends AppCompatActivity {
    Article article;
    TextView text_title, text_author, text_time, text_content;
    ImageView img_news;
    Toolbar toolbar; // Variabel untuk Toolbar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        // --- Inisialisasi semua view ---
        text_title = findViewById(R.id.text_detail_title);
        text_author = findViewById(R.id.text_detail_author);
        text_time = findViewById(R.id.text_detail_time);
        text_content = findViewById(R.id.text_detail_content);
        img_news = findViewById(R.id.img_detail_news);
        toolbar = findViewById(R.id.toolbar); // Inisialisasi Toolbar

        // --- Mengatur Toolbar sebagai ActionBar ---
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true); // Tampilkan tombol kembali (panah)
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        // --- Menambahkan fungsi pada tombol kembali ---
        toolbar.setNavigationOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Fungsi ini sama dengan menekan tombol back fisik di HP
                onBackPressed();
            }
        });

        // Ambil objek Article yang dikirim dari MainActivity
        article = (Article) getIntent().getSerializableExtra("data");

        // --- Set data ke dalam view ---
        text_title.setText(article.getTitle());
        text_author.setText("Penulis: " + (article.getAuthor() != null ? article.getAuthor() : "Tidak diketahui"));
        text_time.setText(article.getPublishedAt()); // Anda bisa memformat tanggal ini nanti

        // Menampilkan konten, jika null tampilkan deskripsi
        if (article.getContent() != null && !article.getContent().isEmpty()) {
            text_content.setText(article.getContent());
        } else {
            text_content.setText(article.getDescription());
        }

        // Muat gambar menggunakan Picasso
        if (article.getUrlToImage() != null && !article.getUrlToImage().isEmpty()) {
            Picasso.get().load(article.getUrlToImage()).into(img_news);
        } else {
            img_news.setImageResource(R.drawable.ic_launcher_background); // Gambar default jika tidak ada
        }
    }
}