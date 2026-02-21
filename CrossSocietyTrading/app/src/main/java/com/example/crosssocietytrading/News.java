package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.adapters.NewsAdapter;
import com.example.crosssocietytrading.adapters.Shops_Adapter;
import com.example.crosssocietytrading.model.News_model;
import com.example.crosssocietytrading.model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class News extends AppCompatActivity {

    RecyclerView recyclerView;
    NewsAdapter newsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_main);

        recyclerView=findViewById(R.id.recyclerview_news);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<News_model> options =
                new FirebaseRecyclerOptions.Builder<News_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("News"), News_model.class)
                        .build();

        newsAdapter =new NewsAdapter(options,this);
        recyclerView.setAdapter(newsAdapter);


    }

    @Override
    protected void onStart() {
        super.onStart();
        newsAdapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        newsAdapter.stopListening();
    }

}
