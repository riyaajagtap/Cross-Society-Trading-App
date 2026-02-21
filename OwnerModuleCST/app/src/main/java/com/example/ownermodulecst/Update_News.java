package com.example.ownermodulecst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.ownermodulecst.Adapters.NewsAdapter;
import com.example.ownermodulecst.Model.News_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class Update_News extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView t1,t2;
    NewsAdapter newsAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_main);

        t1 = findViewById(R.id.create_news_button);
        t2 = findViewById(R.id.news_status);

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

    public void startCreate(View view) {
        startActivity(new Intent(getApplicationContext(), News_Upload.class));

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

    public void seeStatus(View view) {
        startActivity(new Intent(getApplicationContext(), News_Status.class));
    }
}

