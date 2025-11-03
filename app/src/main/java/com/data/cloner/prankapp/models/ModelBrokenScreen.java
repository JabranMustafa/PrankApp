package com.data.cloner.prankapp.models;

public class ModelBrokenScreen {
    int imageView;
    String text;

    public ModelBrokenScreen(int imageView, String text) {
        this.imageView = imageView;
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }



    public int getImageView() {
        return imageView;
    }

    public void setImageView(int imageView) {
        this.imageView = imageView;
    }
}
