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
import com.example.crosssocietytrading.Shop_Items_Activity;
import com.example.crosssocietytrading.Shops_Activity;
import com.example.crosssocietytrading.model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.squareup.picasso.Picasso;

public class Specific_Shop_Adapter extends FirebaseRecyclerAdapter<shops_model, Specific_Shop_Adapter.My_Shops_Adapter> {	//when user clicks on specific shop item, 

        Context context;
        public Specific_Shop_Adapter(@NonNull  FirebaseRecyclerOptions<shops_model> options , Context context) {
            super(options);
        this.context=context;  }

        @Override
        protected void onBindViewHolder(@NonNull My_Shops_Adapter holder, int position, @NonNull shops_model model) {
                holder.setData(model);

            holder.itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) { Intent intent=new Intent(context, Shop_Items_Activity.class);
                    intent.putExtra("key", model.getKey());
                    context.startActivity(intent);

                }
            });


        }

        @NonNull
        @Override
        public My_Shops_Adapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_shops,parent,false);
            return new My_Shops_Adapter(view);
        }


    class My_Shops_Adapter extends RecyclerView.ViewHolder {

        TextView setDesc;
        ImageView setImage;
        TextView setName;


    public My_Shops_Adapter(@NonNull View itemView) {
            super(itemView);
            setDesc = itemView.findViewById(R.id.DescShop);
            setImage = itemView.findViewById(R.id.imageShop);
            setName = itemView.findViewById(R.id.nameShop);


        }

        public void setData(shops_model obj) {

            setDesc.setText(obj.getDescription());
            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getName());

        }
    }
}
