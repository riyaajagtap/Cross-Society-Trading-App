package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.adapters.Shop_Items_Adapter;
import com.example.crosssocietytrading.model.shop_items_model;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

public class Shop_Items_Activity  extends AppCompatActivity {		//get id and phone no which was registered during login to order item from shop

    RecyclerView recyclerView;
    Shop_Items_Adapter shop_items_adapter;
    String phone_pro;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shop_items);

        Intent i = getIntent();
        String id = i.getExtras().getString("key");



        recyclerView=findViewById(R.id.recyclerview_shop_items);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FirebaseRecyclerOptions<shop_items_model> options =
                new FirebaseRecyclerOptions.Builder<shop_items_model>()
                        .setQuery(FirebaseDatabase.getInstance().getReference().child("data").child(id), shop_items_model.class)
                        .build();

        shop_items_adapter =new Shop_Items_Adapter(options,this);
        recyclerView.setAdapter(shop_items_adapter);

    }

    @Override
    protected void onStart() {
        super.onStart();
        shop_items_adapter.startListening();
    }

    @Override
    protected void onStop() {
        super.onStop();
        shop_items_adapter.stopListening();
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

                FirebaseUser user =  FirebaseAuth.getInstance().getCurrentUser();
                String userEmail=user.getEmail();
                String id1 = userEmail.substring(0,5);



                DatabaseReference database = FirebaseDatabase.getInstance().getReference("UsersSignIn");
                database.child(id1).addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        phone_pro = snapshot.child("phone").getValue().toString();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {

                    }
                });

                Intent intent = new Intent(getApplicationContext(), OrderActivity.class);
                Bundle extras = new Bundle();
                extras.putString("key", phone_pro);
                intent.putExtras(extras);
                startActivity(intent);

                break;
        }
        return super.onOptionsItemSelected(item);
    }

}