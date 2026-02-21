package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.adapters.Shops_Adapter;
import com.example.crosssocietytrading.adapters.Specific_Shop_Adapter;
import com.example.crosssocietytrading.model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class Shops_Activity extends AppCompatActivity {


    RecyclerView recyclerView;
    Specific_Shop_Adapter specific_shop_adapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shops);

        Intent i = getIntent();
        String id = i.getExtras().getString("key");

        recyclerView=findViewById(R.id.recyclerview_shop);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<shops_model> options =
                new FirebaseRecyclerOptions.Builder<shops_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child(id), shops_model.class)
                        .build();

        specific_shop_adapter =new Specific_Shop_Adapter(options,this);
        recyclerView.setAdapter(specific_shop_adapter);

    }

    @Override
    protected void onStart() {
        super.onStart();
        specific_shop_adapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        specific_shop_adapter.stopListening();
    }

}


//AppCompatActivity: AppCompatActivity provides features to ActionBar.

//