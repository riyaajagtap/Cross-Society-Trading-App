package com.example.crosssocietytrading;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.adapters.courseAdapter1;
import com.example.crosssocietytrading.model.coursesVideoModel1;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class Genie extends AppCompatActivity {
    RecyclerView recyclerView;
    courseAdapter1 courseAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.ginie_main_layout);

        recyclerView=findViewById(R.id.recyclerview_ginie);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<coursesVideoModel1> options =
                new FirebaseRecyclerOptions.Builder<coursesVideoModel1>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("labors"), coursesVideoModel1.class)
                        .build();

        courseAdapter=new courseAdapter1(options,this);
        recyclerView.setAdapter(courseAdapter);

    }

    @Override
    protected void onStart() {
        super.onStart();
        courseAdapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        courseAdapter.stopListening();
    }

}


