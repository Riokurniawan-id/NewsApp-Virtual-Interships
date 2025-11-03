package com.rio.mynews;

import com.rio.mynews.Models.NewsApiResponse;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface ApiInterface {

    @GET("top-headlines")
    Call<NewsApiResponse> getHeadlines(
            @Query("country") String country,
            @Query("category") String category,
            @Query("q") String query,
            @Query("apiKey") String apiKey
    );

    @GET("everything")
    Call<NewsApiResponse> getEverything(
            @Query("q") String query,
            @Query("sortBy") String sortBy,
            @Query("apiKey") String apiKey
    );


}
