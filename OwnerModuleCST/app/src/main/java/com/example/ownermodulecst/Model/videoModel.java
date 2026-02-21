package com.example.ownermodulecst.Model;

public class videoModel {
    String desc,title,url,key;

    public videoModel(String desc, String title, String url,String key) {
        this.desc = desc;
        this.title = title;
        this.url = url;
        this.key = key;
    }

    public videoModel()
    {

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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}

