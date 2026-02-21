package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.adapters.OrderAdapter;
import com.example.crosssocietytrading.model.order_detail_model;

import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class OrderActivity extends AppCompatActivity {


    RecyclerView recyclerView;
    Button place_order;
    DatabaseReference database,db,db1;
    OrderAdapter orderAdapter;
    String id,id1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        FirebaseUser user =  FirebaseAuth.getInstance().getCurrentUser();
        id1 = user.getUid();


        Intent receivedIntent = getIntent();
        Bundle extras = receivedIntent.getExtras();
        id = extras.getString("key", "");

        place_order = findViewById(R.id.place_order);

        recyclerView=findViewById(R.id.recyclerview1);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));


                FirebaseRecyclerOptions<order_detail_model> options =
                        new FirebaseRecyclerOptions.Builder<order_detail_model>()
                                .setQuery(FirebaseDatabase.getInstance().getReference().child("OrdersDetails").child(id), order_detail_model.class)
                                .build();

                orderAdapter=new OrderAdapter(options,OrderActivity.this,id);
                recyclerView.setAdapter(orderAdapter);


                place_order.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        Intent intent=new Intent(getApplicationContext(), orderInProgress.class);
                        intent.putExtra("key", id);
                        startActivity(intent);
                        finish();
                    }
                });

    }



    @Override
    protected void onStart() {
        super.onStart();
        orderAdapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        orderAdapter.stopListening();
    }

}
