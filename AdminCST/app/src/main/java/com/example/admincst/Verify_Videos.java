package com.example.admincst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.example.admincst.Adapter.videoAdapter;
import com.example.admincst.Model.videoModel;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class Verify_Videos extends AppCompatActivity {


    ViewPager2 viewPager2;
    videoAdapter adapter;

    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_video_verification);


        viewPager2=(ViewPager2)findViewById(R.id.viewpager);

        FirebaseRecyclerOptions<videoModel> options =
                new FirebaseRecyclerOptions.Builder<videoModel>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("videos"), videoModel.class)
                        .build();

        adapter=new videoAdapter(options,Verify_Videos.this);
        viewPager2.setAdapter(adapter);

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

