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


import com.example.ownermodulecst.Model.News_model;
import com.example.ownermodulecst.Model.News_model_for_owner;
import com.example.ownermodulecst.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.squareup.picasso.Picasso;

public class NewsAdapterOwner extends FirebaseRecyclerAdapter<News_model_for_owner, NewsAdapterOwner.MyNewsAdapter> {

    Context context;
    public NewsAdapterOwner(@NonNull FirebaseRecyclerOptions<News_model_for_owner> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull NewsAdapterOwner.MyNewsAdapter holder, int position, @NonNull News_model_for_owner model) {
        holder.setData(model);

    }

    @NonNull
    @Override
    public NewsAdapterOwner.MyNewsAdapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.news_sample_status,parent,false);
        return new NewsAdapterOwner.MyNewsAdapter(view);
    }


    class MyNewsAdapter extends RecyclerView.ViewHolder {



        ImageView setImage;
        TextView setName;
        TextView setStatus;

        public MyNewsAdapter(@NonNull View itemView) {
            super(itemView);



            setImage = itemView.findViewById(R.id.news_image);
            setName = itemView.findViewById(R.id.news_title);
            setStatus = itemView.findViewById(R.id.news_status_1);

        }

        public void setData(News_model_for_owner obj) {


            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getTitle());
            setStatus.setText(obj.getStatus());

        }
    }
}

