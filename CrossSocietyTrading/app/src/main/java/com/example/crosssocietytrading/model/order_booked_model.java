package com.example.crosssocietytrading.model;

public class order_booked_model {

    String address;
    String desc;
    String image;
    String name;
    String person;
    String email;
    String phone;
    String price;
    String orderId;
    String quantity;
    String key;
    String booked;

    public order_booked_model() {

    }

    public order_booked_model(String address, String desc, String image, String name, String person, String email, String phone, String price, String orderId, String quantity, String key, String booked) {
        this.address = address;
        this.desc = desc;
        this.image = image;
        this.name = name;
        this.person = person;
        this.email = email;
        this.phone = phone;
        this.price = price;
        this.orderId = orderId;
        this.quantity = quantity;
        this.key = key;
        this.booked = booked;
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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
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

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = quantity;
    }

    public String getKey() {
        return key;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public String getBooked() {
        return booked;
    }

    public void setBooked(String booked) {
        this.booked = booked;
    }
}
