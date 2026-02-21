package com.example.crosssocietytrading.model;

public class coursesVideoModel1 {

    String image,description,name,title,phone;

    public coursesVideoModel1()
    {}

    public coursesVideoModel1(String description, String image, String name, String title, String phone) {
        this.image = image;
        this.description = description;
        this.name = name;
        this.title = title;
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
