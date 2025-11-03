package com.rio.mynews;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.rio.mynews.Models.Article;
import com.rio.mynews.Models.NewsApiResponse;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {
    RecyclerView recyclerView;
    NewsAdapter adapter;
    ProgressDialog dialog;
    BottomNavigationView bottomNavigationView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dialog = new ProgressDialog(this);
        dialog.setTitle("Mengambil berita...");

        recyclerView = findViewById(R.id.recycler_main);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 1));

        bottomNavigationView = findViewById(R.id.bottom_navigation);
        bottomNavigationView.setOnNavigationItemSelectedListener(item -> {
            String category = "";
            if (item.getItemId() == R.id.nav_general) {
                category = "general";
            } else if (item.getItemId() == R.id.nav_business) {
                category = "business";
            } else if (item.getItemId() == R.id.nav_sports) {
                category = "sports";
            } else if (item.getItemId() == R.id.nav_technology) {
                category = "technology";
            }

            dialog.setTitle("Mengambil berita " + category + "...");
            dialog.show();
            fetchNews(category);
            return true;
        });

        dialog.show();
        fetchNews("general");
    }

    private void fetchNews(String category) {
        ApiInterface apiInterface = ApiClient.getClient().create(ApiInterface.class);
        String apiKey = "4489ed055b2a479a9ae669f4e327bb42";


        Call<NewsApiResponse> call = apiInterface.getHeadlines(null, category, null, apiKey);

        call.enqueue(new Callback<NewsApiResponse>() {
            @Override
            public void onResponse(Call<NewsApiResponse> call, Response<NewsApiResponse> response) {
                dialog.dismiss();

                if (response.isSuccessful() && response.body() != null && response.body().getArticles() != null) {
                    if (response.body().getArticles().isEmpty()) {
                        Toast.makeText(MainActivity.this, "Tidak ada berita yang ditemukan", Toast.LENGTH_SHORT).show();
                    } else {
                        showNews(response.body().getArticles());
                    }
                } else {
                    Toast.makeText(MainActivity.this, "Gagal mendapatkan berita! Kode: " + response.code(), Toast.LENGTH_LONG).show();
                }
            }

            @Override
            public void onFailure(Call<NewsApiResponse> call, Throwable t) {
                dialog.dismiss();
                Toast.makeText(MainActivity.this, "Gagal terhubung ke server: " + t.getLocalizedMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void showNews(List<Article> articles) {
        adapter = new NewsAdapter(this, articles);
        recyclerView.setAdapter(adapter);
    }
}