package com.example.crosssocietytrading.adapters;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.crosssocietytrading.R;
import com.example.crosssocietytrading.Shops_Activity;
import com.example.crosssocietytrading.model.shops_model;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class Shops_Adapter extends FirebaseRecyclerAdapter<shops_model, Shops_Adapter.MyShops_Adapter> 
{

    Context context;
    public Shops_Adapter(@NonNull FirebaseRecyclerOptions<shops_model> options , Context context) {
        super(options);
        this.context=context;  
}

    @Override
    protected void onBindViewHolder(@NonNull MyShops_Adapter holder, int position, @NonNull shops_model model) {
        holder.setData(model);


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) { Intent intent=new Intent(context, Shops_Activity.class);
                intent.putExtra("key", model.getKey());
                context.startActivity(intent);

            }
        });
    }

    @NonNull
    @Override
    public MyShops_Adapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.sample_shops,parent,false);
        return new MyShops_Adapter(view);
    }


    class MyShops_Adapter extends RecyclerView.ViewHolder {


        TextView setDesc;
        ImageView setImage;
        TextView setName;


        public MyShops_Adapter(@NonNull View itemView) {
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

// The LayoutInflater class is used to instantiate the contents of layout XML files into their corresponding View objects.In other words, 
it takes an XML file as input and builds the View objects from it.

// Inflate means reading a layout XML (often given as parameter) to translate them in Java code. This process happens: in an activity (the main process) or a fragment.

//Picasso widely used image download libraries in Android.Created and maintained by Square. 
Powerful image download and caching library for Android. Picasso simplifies the process of loading images from external URLs and displays them on your application.

//onBindViewHolder():onBindViewHolder(VH holder, int position) Called by RecyclerView to display the data at the specified position.