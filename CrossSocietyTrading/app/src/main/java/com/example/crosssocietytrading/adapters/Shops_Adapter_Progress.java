package com.example.crosssocietytrading.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.R;
import com.example.crosssocietytrading.model.order_booked_model;
import com.example.crosssocietytrading.model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class Shops_Adapter_Progress extends FirebaseRecyclerAdapter<order_booked_model, Shops_Adapter_Progress.MyShops_Adapter> {

    Context context;
    int price;
    String id;
    ArrayList<String> arrayOfList = new ArrayList<String>();

    public Shops_Adapter_Progress(@NonNull FirebaseRecyclerOptions<order_booked_model> options , Context context, String id) {
        super(options);
        this.context=context;
        this.id = id; }

    @Override
    protected void onBindViewHolder(@NonNull MyShops_Adapter holder, int position, @NonNull order_booked_model model) {
        holder.setData(model);



    }

    @NonNull
    @Override
    public MyShops_Adapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_items_inprogress,parent,false);
        return new MyShops_Adapter(view);
    }


    class MyShops_Adapter extends RecyclerView.ViewHolder {


        TextView setName;
        TextView setOrderID;
        TextView setPrice;
        TextView setQuantity;
        TextView setPhoneNum;
        ImageView setImage;
        TextView setAddress;
        TextView progress;


        public MyShops_Adapter(@NonNull View itemView) {
            super(itemView);


            setName = itemView.findViewById(R.id.name);
            setOrderID = itemView.findViewById(R.id.order_id);
            setPrice = itemView.findViewById(R.id.orderPrice);
            setQuantity = itemView.findViewById(R.id.orderQuantity);
            setPhoneNum = itemView.findViewById(R.id.phone_num);
            setImage = itemView.findViewById(R.id.imageview);
            setAddress = itemView.findViewById(R.id.address);
            progress = itemView.findViewById(R.id.order_status);

        }

        public void setData(order_booked_model obj) {

            if(obj.getBooked().equals("Order Placed"))
            {
                DatabaseReference db;
                db= FirebaseDatabase.getInstance().getReference("OrderConfirmed");
                String priceString = obj.getPrice();
                int price1 = Integer.parseInt(priceString);
                price = price1 + price;
                arrayOfList.add(obj.getName());

                String TotalPrice = String.valueOf(price);
                db.child(id).child("Total Price").setValue(TotalPrice);
                db.child(id).child("Total Items").setValue(arrayOfList);
            }

            setName.setText(obj.getName());
            setOrderID.setText(obj.getOrderId());
            setPrice.setText(obj.getPrice());
            setQuantity.setText(obj.getQuantity());
            setPhoneNum.setText(obj.getPhone());
            setAddress.setText(obj.getAddress());
            Picasso.get().load(obj.getImage()).into(setImage);
            progress.setText(obj.getBooked());

        }
    }
}
