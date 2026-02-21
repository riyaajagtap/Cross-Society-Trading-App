package com.example.crosssocietytrading.model;

public class shops_model {

    String image,name,description,key;

    public shops_model() {

    }

    public shops_model(String image, String name, String description,String key) {		// set and disp img,name,desc,key of the item in recyclerview list from fbdb
        this.image = image;
        this.name = name;
        this.description = description;
        this.key = key;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

}
