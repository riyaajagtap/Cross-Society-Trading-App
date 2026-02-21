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

import com.example.crosssocietytrading.Ginie_Confirmation;
import com.example.crosssocietytrading.R;
import com.example.crosssocietytrading.model.coursesVideoModel1;
import com.firebase.ui.database.FirebaseRecyclerAdapter;
import com.firebase.ui.database.FirebaseRecyclerOptions;
import com.google.firebase.database.FirebaseDatabase;
import com.squareup.picasso.Picasso;

public class courseAdapter1 extends FirebaseRecyclerAdapter<coursesVideoModel1, courseAdapter1.MyCourseAdapter> {

    FirebaseDatabase firebaseDatabase;
    Context context;
    public courseAdapter1(@NonNull FirebaseRecyclerOptions<coursesVideoModel1> options , Context context) {
        super(options);
        this.context=context;  }

    @Override
    protected void onBindViewHolder(@NonNull courseAdapter1.MyCourseAdapter holder, int position, @NonNull coursesVideoModel1 model) {
        holder.setData(model);




        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, Ginie_Confirmation.class);
                intent.putExtra("name", model.getName());
                intent.putExtra("phone", model.getPhone());
                intent.putExtra("desc", model.getDescription());
                context.startActivity(intent);

            }
        });
    }

    @NonNull
    @Override
    public courseAdapter1.MyCourseAdapter onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view= LayoutInflater.from(parent.getContext()).inflate(R.layout.single_column_course,parent,false);
        return new courseAdapter1.MyCourseAdapter(view);
    }


    class MyCourseAdapter extends RecyclerView.ViewHolder {

        ImageView setImage;
        TextView name,description;

        public MyCourseAdapter(@NonNull View itemView) {
            super(itemView);
            setImage = itemView.findViewById(R.id.imageCourse);
            name = itemView.findViewById(R.id.nameCourse);
            description = itemView.findViewById(R.id.descCourse);
        }

        public void setData(coursesVideoModel1 obj) {
            name.setText(obj.getTitle());
            description.setText(obj.getDescription());
            Picasso.get().load(obj.getImage()).into(setImage);
        }
    }


}
