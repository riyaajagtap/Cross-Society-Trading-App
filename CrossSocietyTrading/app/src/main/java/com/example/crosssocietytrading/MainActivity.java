package com.example.crosssocietytrading;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import com.example.crosssocietytrading.adapters.Shops_Adapter;

import com.example.crosssocietytrading.model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    Shops_Adapter shops_adapter;
    TextView entertainmentBtn,profile,ginie;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        entertainmentBtn = findViewById(R.id.videobtn);		//3 buttons created
        profile = findViewById(R.id.profile);
        ginie = findViewById(R.id.ginie);

        recyclerView=findViewById(R.id.recyclerview);	
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<shops_model> options =
                new FirebaseRecyclerOptions.Builder<shops_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("shopsdata"), shops_model.class)		//get shops data from firebase db and disp in form of recyclerview
                        .build();

        shops_adapter =new Shops_Adapter(options,this);
        recyclerView.setAdapter(shops_adapter);

        entertainmentBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Entertainment.class));
                overridePendingTransition(R.anim.slide_in_left,R.anim.stay);
            }
        });

        ginie.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this,Genie.class));
                overridePendingTransition(R.anim.slide_in_left,R.anim.stay);
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(MainActivity.this,Profile.class));
                overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        shops_adapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        shops_adapter.stopListening();
    }

}


// setHasFixedSize(): setHasFixedSize(true) means the RecyclerView has children (items) that has fixed width and height.
 This allows the RecyclerView to optimize better by figuring out the exact height and width of the entire list based on the your adapter.

//findViewById(): Finds a view that was identified by the android.

//FirebaseRecyclerOptions: 

//