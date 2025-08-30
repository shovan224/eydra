package com.tom.eyedra;

public class Product {
    private String name;
    private String description;
    private int price;
    private int imageResId;
    private boolean favorite;

    public Product(String name, String description, int price, int imageResId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResId = imageResId;
        this.favorite = false;
    }
    public String getName() { return name; }
    public String getDescription() { return description; }
    public int getPrice() { return price; }
    public int getImageResId() { return imageResId; }
    public boolean isFavorite() { return favorite; }
    public void setName(String name) { this.name = name; }
    public void setDescription(String description) { this.description = description; }
    public void setPrice(int price) { this.price = price; }
    public void setImageResId(int imageResId) { this.imageResId = imageResId; }
    public void setFavorite(boolean favorite) { this.favorite = favorite; }
}
