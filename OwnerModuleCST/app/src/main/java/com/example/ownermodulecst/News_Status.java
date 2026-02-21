package com.example.ownermodulecst;

import android.os.Bundle;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ownermodulecst.Adapters.NewsAdapterOwner;
import com.example.ownermodulecst.Model.News_model_for_owner;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class News_Status extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView t1;
    NewsAdapterOwner newsAdapterOwner;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.news_status_main);

        recyclerView=findViewById(R.id.recyclerview_news_status);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<News_model_for_owner> options =
                new FirebaseRecyclerOptions.Builder<News_model_for_owner>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("NewsForOwner"), News_model_for_owner.class)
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
