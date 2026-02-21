package com.example.crosssocietytrading.model;

public class shop_items_model {

    String desc,image,name,price,key;

    public shop_items_model(String desc, String image, String name, String price, String key) {
        this.desc = desc;
        this.image = image;
        this.name = name;
        this.price = price;
        this.key = key;
    }

    public shop_items_model() {

    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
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

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }
}
