package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class OrderSummary extends AppCompatActivity {

    TextView price_final, items;
    Button shop;
    static int arr = 0;
    String price;
    DatabaseReference databaseReference,db,db1;
    String id;
    ArrayList<String> arrayOfList = new ArrayList<String>();

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_placed);

        items = findViewById(R.id.item_list);
        price_final = findViewById(R.id.final_price);
        shop = findViewById(R.id.btn_main);


        Intent intent = getIntent();
        id = intent.getExtras().getString("key");

        databaseReference = FirebaseDatabase.getInstance().getReference("OrderConfirmed");
        databaseReference.child(id).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                price = snapshot.child("Total Price").getValue().toString();
                price_final.setText(price);

                int size = (int) snapshot.child("Total Items").getChildrenCount();

                for(int i=0;i<size;i++)
                {
                    arrayOfList.add(snapshot.child("Total Items").child(String.valueOf(i)).getValue().toString());
                }
                String text="";
                for (String details : arrayOfList) {
                    text = text + details + "\n";
                }
                items.setText(text);

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(OrderSummary.this, "Error ! Please contact admin", Toast.LENGTH_SHORT).show();
            }
        });





        shop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                db = FirebaseDatabase.getInstance().getReference("OrderHistory");
                db.child(id).child("listofitems").setValue(arrayOfList);
                db.child(id).child("totalprice").setValue(price);

                db1 = FirebaseDatabase.getInstance().getReference("OrderConfirmed").child(id);
                db1.removeValue();
                startActivity(new Intent(OrderSummary.this,MainActivity.class));
                finish();
            }
        });
    }


}