package com.example.admincst;

import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.admincst.Adapter.NewsAdapter;
import com.example.admincst.Adapter.NewsAdapterOwner;
import com.example.admincst.Model.News_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class Verify_Owner_News extends AppCompatActivity {

    RecyclerView recyclerView;
    NewsAdapterOwner newsAdapterOwner;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_owner_verify);

        recyclerView=findViewById(R.id.recyclerview_news_owner);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<News_model> options =
                new FirebaseRecyclerOptions.Builder<News_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("NewsFromOwner"), News_model.class)
                        .build();

        newsAdapterOwner = new NewsAdapterOwner(options,this);
        recyclerView.setAdapter(newsAdapterOwner);


    }

    @Override
    protected void onStart() {
        super.onStart();
        newsAdapterOwner.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        newsAdapterOwner.stopListening();
    }


}
