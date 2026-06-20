package com.ecommerce.sbecom.model;

import javax.swing.text.html.parser.Entity;

@Entity
public class Category {
    private Long categoryId;
    private String categoryName;

        public Long getCateogryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCateogryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }


}


