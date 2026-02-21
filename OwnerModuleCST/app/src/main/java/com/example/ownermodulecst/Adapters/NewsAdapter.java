package com.example.ownermodulecst.Adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.ownermodulecst.Model.News_model;
import com.example.ownermodulecst.News_Details;
import com.example.ownermodulecst.R;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;


public class NewsAdapter extends FirebaseRecyclerAdapter<News_model, NewsAdapter.MyNewsAdapter> {

    Context context;
    DatabaseReference databaseReference,db2;

    public NewsAdapter(@NonNull FirebaseRecyclerOptions<News_model> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull NewsAdapter.MyNewsAdapter holder, int position, @NonNull News_model model) {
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
    public NewsAdapter.MyNewsAdapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.news_sample,parent,false);
        return new NewsAdapter.MyNewsAdapter(view);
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

