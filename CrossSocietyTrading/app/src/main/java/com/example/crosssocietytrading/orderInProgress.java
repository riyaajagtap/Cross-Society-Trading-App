package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.adapters.OrderAdapter;
import com.example.crosssocietytrading.adapters.Shops_Adapter_Progress;
import com.example.crosssocietytrading.model.order_booked_model;
import com.example.crosssocietytrading.model.order_detail_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class orderInProgress extends AppCompatActivity {

    String id;
    DatabaseReference database,db,db1;
    RecyclerView recyclerView;
    Shops_Adapter_Progress shops_adapter_progress;
    Button generate;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inprocess);

        Intent intent = getIntent();
        id = intent.getExtras().getString("key");

        recyclerView=findViewById(R.id.recyclerview1);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<order_booked_model> options =
                new FirebaseRecyclerOptions.Builder<order_booked_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("OrdersPlaced").child(id), order_booked_model.class)
                        .build();

        shops_adapter_progress = new Shops_Adapter_Progress(options,this,id);
        recyclerView.setAdapter(shops_adapter_progress);




    }


    @Override
    protected void onStart() {
        super.onStart();
        shops_adapter_progress.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        shops_adapter_progress.stopListening();
    }


    public void GetSummary(View view) {
        Intent intent=new Intent(getApplicationContext(), OrderSummary.class);
        intent.putExtra("key", id);
        startActivity(intent);
        finish();
    }
}
