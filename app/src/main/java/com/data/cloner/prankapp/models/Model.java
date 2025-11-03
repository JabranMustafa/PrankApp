package com.data.cloner.prankapp.models;

import com.data.cloner.prankapp.favorite.GsonUtil;

public class Model {
    String categoryName;
    int categoryImage;
    private int isLiked;
//    private String idStory;

//    public String getIdStory() {
//        return idStory;
//    }
//
//    public void setIdStory(String idStory) {
//        this.idStory = idStory;
//    }

    public int getIsLiked() {
        return isLiked;
    }

    public void setIsLiked(int isLiked) {
        this.isLiked = isLiked;
    }

    public Model(String categoryName, int categoryImage) {
        this.categoryName = categoryName;
        this.categoryImage = categoryImage;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public int getCategoryImage() {
        return categoryImage;
    }

    public void setCategoryImage(int categoryImage) {
        this.categoryImage = categoryImage;
    }
    @Override
    public String toString() {
        return GsonUtil.convertToJSON(this);
    }
}
