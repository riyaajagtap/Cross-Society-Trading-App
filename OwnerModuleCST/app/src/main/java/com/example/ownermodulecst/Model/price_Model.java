package com.example.ownermodulecst.Model;

public class price_Model {

    String desc,image,name,price,key;

    public price_Model()
    {}

    public price_Model(String desc, String image, String name, String price, String key) {
        this.desc = desc;
        this.image = image;
        this.name = name;
        this.price = price;
        this.key = key;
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
