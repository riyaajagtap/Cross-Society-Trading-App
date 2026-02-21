package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.crosssocietytrading.adapters.videoAdapter;
import com.example.crosssocietytrading.model.videoModel;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class Entertainment extends AppCompatActivity 
{

    TextView t1;
    ViewPager2 viewPager2;
    videoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.entertainment);
        t1=(TextView)findViewById(R.id.videoadd);

        viewPager2=(ViewPager2)findViewById(R.id.viewpager);

        FirebaseRecyclerOptions<videoModel> options =
                new FirebaseRecyclerOptions.Builder<videoModel>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("User Videos"), videoModel.class)
                        .build();

        adapter=new videoAdapter(options);
        viewPager2.setAdapter(adapter);

    }

    public void startCreate(View view) {
        startActivity(new Intent(getApplicationContext(), News.class));
        overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
    }



    @Override
    protected void onStart() {
        super.onStart();
        adapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        adapter.stopListening();
    }
}

//ViewPager2: supports paging through a modifiable collection of fragments, calling notifyDatasetChanged() to update the UI when the underlying collection changes. 
This means that your app can dynamically modify the fragment collection at runtime, and ViewPager2 will correctly display the modified collection.

//