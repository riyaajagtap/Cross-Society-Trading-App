package com.example.ownermodulecst.Model;


public class News_model_for_owner
{

    String description,image,title,status;

    public News_model_for_owner(String description, String image, String title, String status) {
        this.description = description;
        this.image = image;
        this.title = title;
        this.status = status;
    }

    public News_model_for_owner()
    {}

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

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