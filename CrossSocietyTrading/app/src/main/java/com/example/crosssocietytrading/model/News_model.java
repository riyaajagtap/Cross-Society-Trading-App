package com.example.crosssocietytrading.model;


public class News_model
{

    String description,image,title;

    public News_model(String description, String image, String title) {
        this.description = description;
        this.image = image;
        this.title = title;
    }

    public News_model()
    {}

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }
}