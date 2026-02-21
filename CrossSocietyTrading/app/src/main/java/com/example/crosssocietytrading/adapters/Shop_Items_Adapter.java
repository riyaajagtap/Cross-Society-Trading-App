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
import com.example.crosssocietytrading.Shops_order_detail_activity;
import com.example.crosssocietytrading.model.shop_items_model;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class Shop_Items_Adapter extends FirebaseRecyclerAdapter<shop_items_model, Shop_Items_Adapter.Shop_item> {

        FirebaseDatabase firebaseDatabase;
        Context context;
        public Shop_Items_Adapter(@NonNull FirebaseRecyclerOptions<shop_items_model> options , Context context) {
            super(options);
            this.context=context;  }

        @Override
        protected void onBindViewHolder(@NonNull Shop_item holder, int position, @NonNull shop_items_model model) {
        holder.setData(model);


        holder.itemView.setOnClickListener(new View.OnClickListener() {
        @Override

        public void onClick(View v) {
            Intent intent=new Intent(context, Shops_order_detail_activity.class);
            intent.putExtra("desc", model.getDesc());
            intent.putExtra("image", model.getImage());
            intent.putExtra("name", model.getName());
            intent.putExtra("price", model.getPrice());
            intent.putExtra("key",model.getKey());
            context.startActivity(intent);
            }
        });

        }

        @NonNull
        @Override

            public Shop_item onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_items,parent,false);
                return new Shop_item(view);
            }


        class Shop_item extends RecyclerView.ViewHolder {


        TextView setDesc;
        ImageView setImage;
        TextView setName;
        TextView setPrice;

        public Shop_item(@NonNull View itemView) {
            super(itemView);


            setDesc = itemView.findViewById(R.id.description);
            setImage = itemView.findViewById(R.id.imageview);
            setName = itemView.findViewById(R.id.name);
            setPrice = itemView.findViewById(R.id.orderPrice);

        }

        public void setData(shop_items_model obj) {

            setDesc.setText(obj.getDesc());
            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getName());
            setPrice.setText(obj.getPrice());
        }
    }
}
