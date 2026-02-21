package com.example.ownermodulecst.Adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ownermodulecst.OrderConfirmed;
import com.example.ownermodulecst.R;
import com.example.ownermodulecst.Model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.squareup.picasso.Picasso;

public class Shops_Adapter extends FirebaseRecyclerAdapter<shops_model, Shops_Adapter.MyShops_Adapter> {

    Context context;
    public Shops_Adapter(@NonNull FirebaseRecyclerOptions<shops_model> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull MyShops_Adapter holder, int position, @NonNull shops_model model) {
        holder.setData(model);


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, OrderConfirmed.class);
                intent.putExtra("key", model.getKey());
                intent.putExtra("address", model.getAddress());
                intent.putExtra("email", model.getEmail());
                intent.putExtra("name", model.getName());
                intent.putExtra("orderID", model.getOrderId());
                intent.putExtra("person", model.getPerson());
                intent.putExtra("phone", model.getPhone());
                intent.putExtra("price", model.getPrice());
                intent.putExtra("quantity", model.getQuantity());
                intent.putExtra("desc", model.getDesc());
                intent.putExtra("image", model.getImage());
                context.startActivity(intent);
            }
        });
    }

    @NonNull
    @Override
    public MyShops_Adapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_items,parent,false);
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


        public MyShops_Adapter(@NonNull View itemView) {
            super(itemView);


            setName = itemView.findViewById(R.id.name);
            setOrderID = itemView.findViewById(R.id.order_id);
            setPrice = itemView.findViewById(R.id.orderPrice);
            setQuantity = itemView.findViewById(R.id.orderQuantity);
            setPhoneNum = itemView.findViewById(R.id.phone_num);
            setImage = itemView.findViewById(R.id.imageview);
            setAddress = itemView.findViewById(R.id.address);

        }

        public void setData(shops_model obj) {

            setName.setText(obj.getName());
            setOrderID.setText(obj.getOrderId());
            setPrice.setText(obj.getPrice());
            setQuantity.setText(obj.getQuantity());
            setPhoneNum.setText(obj.getPhone());
            setAddress.setText(obj.getAddress());
            Picasso.get().load(obj.getImage()).into(setImage);


        }
    }
}
