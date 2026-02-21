package com.example.crosssocietytrading.model;

public class order_detail_model {

    String address;
    String desc;
    String image;
    String name;
    String person;
    String phone;
    String price;
    String orderId;
    String quantity;
    String key;
    String email;

    public order_detail_model() {

    }

    public order_detail_model(String address, String desc, String image, String name, String person, String phone, String price, String orderId, String quantity, String key, String email) {
        this.address = address;
        this.desc = desc;
        this.image = image;
        this.name = name;
        this.person = person;
        this.phone = phone;
        this.price = price;
        this.orderId = orderId;
        this.quantity = quantity;
        this.key = key;
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public String getPerson() {
        return person;
    }

    public void setPerson(String person) {
        this.person = person;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }
}
