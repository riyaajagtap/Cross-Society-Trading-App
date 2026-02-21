package com.example.ownermodulecst;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.ownermodulecst.Model.order_booked_model;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class OrderConfirmed extends AppCompatActivity {


    String address,email,key,name,orderID,person,phone,price,quantity,desc,image;
    TextView email_view,add_view,name_view,person_view,phone_view,price_view,orderID_view,quantity_view;
    Button confirm,cancel;
    DatabaseReference databaseReference,db1,db2,db3,db4,db5,db6,db7;
    order_booked_model model1,model2;


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_confirmation);


        Intent intent = getIntent();
        email = intent.getExtras().getString("email");
        address = intent.getExtras().getString("address");
        name = intent.getExtras().getString("name");
        person = intent.getExtras().getString("person");
        phone = intent.getExtras().getString("phone");
        price = intent.getExtras().getString("price");
        orderID = intent.getExtras().getString("orderID");
        quantity = intent.getExtras().getString("quantity");
        key = intent.getExtras().getString("key");
        desc = intent.getExtras().getString("desc");
        image = intent.getExtras().getString("image");

        model1 = new order_booked_model();


        email_view = findViewById(R.id.order_email);
        add_view = findViewById(R.id.order_address);
        name_view = findViewById(R.id.order_item_name);
        person_view = findViewById(R.id.order_name);
        phone_view = findViewById(R.id.order_phone);
        price_view = findViewById(R.id.order_amount);
        orderID_view = findViewById(R.id.order_orderid);
        quantity_view = findViewById(R.id.order_quantity);
        confirm = findViewById(R.id.btn_accept);
        cancel = findViewById(R.id.btn_cancel);

        email_view.setText(email);
        add_view.setText(address);
        name_view.setText(name);
        person_view.setText(person);
        phone_view.setText(phone);
        price_view.setText(price);
        orderID_view.setText(orderID);
        quantity_view.setText(quantity);

        confirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                databaseReference= FirebaseDatabase.getInstance().getReference("OrdersPlaced");
                db1= FirebaseDatabase.getInstance().getReference("Orders_Placed_For_Owners_History");


                String phase = "Order Placed";
                model1.setAddress(address);
                model1.setEmail(email);
                model1.setDesc(desc);
                model1.setImage(image);
                model1.setKey(key);
                model1.setName(name);
                model1.setOrderId(orderID);
                model1.setPerson(person);
                model1.setPhone(phone);
                model1.setPrice(price);
                model1.setQuantity(quantity);
                model1.setBooked(phase);

                databaseReference.child(phone).child(orderID+person).setValue(model1);
                db1.child(key).child(orderID+person).setValue(model1);


                db2 = FirebaseDatabase.getInstance().getReference("Orders_For_Owner").child(key).child(orderID+person);
                db2.removeValue();
                db6 = FirebaseDatabase.getInstance().getReference("OrdersDetails").child(phone).child(orderID+person);
                db6.removeValue();

                Toast.makeText(OrderConfirmed.this, "Order Placed! Have a nice day", Toast.LENGTH_LONG).show();

                startActivity(new Intent(OrderConfirmed.this,MainActivity.class));
                finish();
            }
        });


        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                db3 = FirebaseDatabase.getInstance().getReference("OrdersPlaced");
                db4= FirebaseDatabase.getInstance().getReference("Orders_Placed_For_Owners_History");



                model2 = new order_booked_model();

                String phase = "Order Cancelled";
                model2.setAddress(address);
                model2.setEmail(email);
                model2.setDesc(desc);
                model2.setImage(image);
                model2.setKey(key);
                model2.setName(name);
                model2.setOrderId(orderID);
                model2.setPerson(person);
                model2.setPhone(phone);
                model2.setPrice(price);
                model2.setQuantity(quantity);
                model2.setBooked(phase);

                db3.child(phone).child(orderID+person).setValue(model2);
                db4.child(key).child(orderID+person).setValue(model2);


                db5 = FirebaseDatabase.getInstance().getReference("Orders_For_Owner").child(key).child(orderID+person);
                db5.removeValue();
                db7 = FirebaseDatabase.getInstance().getReference("OrdersDetails").child(phone).child(orderID+person);
                db7.removeValue();

                Toast.makeText(OrderConfirmed.this, "Order Cancelled! Thank You", Toast.LENGTH_LONG).show();

                startActivity(new Intent(OrderConfirmed.this,MainActivity.class));
                finish();
            }
        });


    }
}
