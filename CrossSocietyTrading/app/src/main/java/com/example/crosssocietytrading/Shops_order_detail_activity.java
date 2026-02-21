package com.example.crosssocietytrading;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.crosssocietytrading.model.order_detail_model;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.squareup.picasso.Picasso;

import java.util.Random;

public class Shops_order_detail_activity extends AppCompatActivity {

    int int_price=0,quantity;
    private static int id;
    static int originalPrice ;
    ImageView plus,minus;
    TextView pName,pAddress,pPhone;
    TextView setDesc;
    ImageView setImage;
    TextView setName;
    TextView setPrice;
    TextView setQuantity;
    Button orderNow;
    String num,pri,s;
    String desc,img,Fname,price,id1,key,name_pro,email_pro,pass_pro,phone_pro,address;

    DatabaseReference databaseReference,db,db1;
    order_detail_model member;



    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


        setContentView(R.layout.activity_order_details);
        pName=findViewById(R.id.nameBox);
        pAddress=findViewById(R.id.addressBox);
        pPhone=findViewById(R.id.phoneBox);
        plus= findViewById(R.id.add);
        minus= findViewById(R.id.subract);
        setDesc = findViewById(R.id.detailDescription);
        setImage = findViewById(R.id.detailImage);
        setName = findViewById(R.id.nameLb1);
        setPrice = findViewById(R.id.pricelb);
        setQuantity= findViewById(R.id.quantity);
        orderNow=findViewById(R.id.insertBtn);

        databaseReference= FirebaseDatabase.getInstance().getReference("OrdersDetails");
        db = FirebaseDatabase.getInstance().getReference("Orders_For_Owner");
        member=new order_detail_model();


        num= (String) setQuantity.getText();


        Intent intent=getIntent();
        desc  =  intent.getExtras().getString("desc");
        img   =   intent.getExtras().getString("image");
        Fname = intent.getExtras().getString("name");
        price = intent.getExtras().getString("price");
        key = intent.getExtras().getString("key");

        pri=price;
        quantity=Integer.parseInt(num);
        int_price=Integer.parseInt(pri);
        originalPrice=int_price;

        FirebaseUser user =  FirebaseAuth.getInstance().getCurrentUser();
        id1 = user.getUid().toString();



        db1 = FirebaseDatabase.getInstance().getReference("UsersSignIn");
        db1.child(id1).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                email_pro = snapshot.child("email").getValue().toString();
                name_pro = snapshot.child("name").getValue().toString();
                pass_pro = snapshot.child("password").getValue().toString();
                phone_pro = snapshot.child("phone").getValue().toString();
                address = snapshot.child("address").getValue().toString();


                pName.setText(name_pro);
                pPhone.setText(phone_pro);
                pAddress.setText(address);

            }


            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });




        setDesc.setText(desc);
        Picasso.get().load(img).into(setImage);
        setName.setText(Fname);
        setPrice.setText(price);


        plus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantity=quantity+1;
                int_price=originalPrice*quantity;
                num=String.valueOf(quantity);
                setQuantity.setText(num);
                pri=String.valueOf(int_price);
                setPrice.setText(pri);
            }
        });

        minus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantity=quantity-1;
                int_price=originalPrice*quantity;
                num=String.valueOf(quantity);
                setQuantity.setText(num);
                pri=String.valueOf(int_price);
                setPrice.setText(pri);
            }
        });

        orderNow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                final Random myRandom = new Random();
                String address_edit = pAddress.getText().toString();

                if (TextUtils.isEmpty(address_edit)) {
                    pAddress.setError("Address is required");
                    return;
                }
                if (address_edit.length() < 6) {
                    pAddress.setError("Addresss is short and invalid, Re-enter");
                    return;
                }


                member.setAddress(pAddress.getText().toString());
                member.setDesc(desc);
                member.setImage(img);
                member.setName(Fname);
                member.setPerson(pName.getText().toString());
                member.setPhone(pPhone.getText().toString());
                member.setQuantity(setQuantity.getText().toString());
                member.setKey(key);
                member.setEmail(email_pro);
                String pric = String.valueOf(pri);
                member.setPrice(pric);
                String id2 = String.valueOf(myRandom.nextInt(1000000));
                member.setOrderId(id2);


                databaseReference.child(phone_pro).child(id2+pName.getText().toString()).setValue(member);
                db.child(key).child(id2+pName.getText().toString()).setValue(member);
                Toast.makeText(Shops_order_detail_activity.this, "Order Done", Toast.LENGTH_LONG).show();



                Intent intent = new Intent(getApplicationContext(), OrderActivity.class);
                Bundle extras = new Bundle();
                extras.putString("key", phone_pro);
                intent.putExtras(extras);
                startActivity(intent);

                finish();

            }
            });

        }

}
