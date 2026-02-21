package com.example.ownermodulecst;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ownermodulecst.Adapters.Shops_Adapter;
import com.example.ownermodulecst.Model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;

public class activity_main_order extends AppCompatActivity {

    RecyclerView recyclerView;
    Shops_Adapter shops_adapter;
    String id;
    TextView updatePriceBtn,entertainmentBtn,profile,news;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_orders);

        Intent receivedIntent = getIntent();
        Bundle extras = receivedIntent.getExtras();
        id = extras.getString("key", "");

        updatePriceBtn = findViewById(R.id.updatePrice);
        entertainmentBtn = findViewById(R.id.videobtn);
        profile = findViewById(R.id.profile);
        news = findViewById(R.id.newsbtn);

        recyclerView=findViewById(R.id.recyclerview);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<shops_model> options =
                new FirebaseRecyclerOptions.Builder<shops_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("Orders_For_Owner").child(id), shops_model.class)
                        .build();

        shops_adapter =new Shops_Adapter(options,this);
        recyclerView.setAdapter(shops_adapter);

        entertainmentBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(activity_main_order.this,Entertainment.class));
                overridePendingTransition(R.anim.slide_in_left,R.anim.stay);
            }
        });

        updatePriceBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(),UpdatePrice.class);
                Bundle extras = new Bundle();
                extras.putString("key", id);
                intent.putExtras(extras);
                startActivity(intent);

                overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
            }
        });

        news.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(activity_main_order.this,Update_News.class));
                overridePendingTransition(R.anim.slide_in_right,R.anim.stay);
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                startActivity(new Intent(activity_main_order.this,Profile.class));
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
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.orders:

                Intent intent = new Intent(getApplicationContext(),OrderHistory.class);
                Bundle extras = new Bundle();
                extras.putString("key", id);
                intent.putExtras(extras);
                startActivity(intent);
                overridePendingTransition(R.anim.slide_in_left,R.anim.stay);
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
