package com.example.ownermodulecst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;


import com.example.ownermodulecst.Adapters.PriceViewHolder;
import com.example.ownermodulecst.Model.price_Model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class UpdatePrice extends AppCompatActivity {
    RecyclerView recyclerView;
    PriceViewHolder viewHolder;
    Button button;
    String id;
    FirebaseDatabase firebaseDatabase;
    DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_update_price);
        button = findViewById(R.id.MainMenu);

        Intent receivedIntent = getIntent();
        Bundle extras = receivedIntent.getExtras();
        id = extras.getString("key", "");

        recyclerView=findViewById(R.id.recyclerview2);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<price_Model> options =
                new FirebaseRecyclerOptions.Builder<price_Model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("data").child(id), price_Model.class)
                        .build();

        viewHolder=new PriceViewHolder(options,this);
        recyclerView.setAdapter(viewHolder);

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                  startActivity(new Intent(UpdatePrice.this,MainActivity.class));
            }
        });

    }

    @Override
    protected void onStart() {
        super.onStart();
        viewHolder.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        viewHolder.stopListening();
    }

}


