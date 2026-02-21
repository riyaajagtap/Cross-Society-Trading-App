package com.example.admincst.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;


import com.example.admincst.Model.News_model;
import com.example.admincst.News_Details;
import com.example.admincst.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.squareup.picasso.Picasso;

public class NewsAdapterOwner extends FirebaseRecyclerAdapter<News_model, NewsAdapterOwner.MyNewsAdapter> {

    Context context;
    public NewsAdapterOwner(@NonNull FirebaseRecyclerOptions<News_model> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull NewsAdapterOwner.MyNewsAdapter holder, int position, @NonNull News_model model) {
        holder.setData(model);


        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(context, News_Details.class);
                intent.putExtra("desc", model.getDescription());
                intent.putExtra("image", model.getImage());
                intent.putExtra("title", model.getTitle());
                context.startActivity(intent);

            }
        });
    }

    @NonNull
    @Override
    public NewsAdapterOwner.MyNewsAdapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.news_sample,parent,false);
        return new NewsAdapterOwner.MyNewsAdapter(view);
    }


    class MyNewsAdapter extends RecyclerView.ViewHolder {



        ImageView setImage;
        TextView setName;


        public MyNewsAdapter(@NonNull View itemView) {
            super(itemView);



            setImage = itemView.findViewById(R.id.news_image);
            setName = itemView.findViewById(R.id.news_title);


        }

        public void setData(News_model obj) {


            Picasso.get().load(obj.getImage()).into(setImage);
            setName.setText(obj.getTitle());

        }
    }
}

