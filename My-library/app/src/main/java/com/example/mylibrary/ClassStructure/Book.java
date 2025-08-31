package com.example.mylibrary.ClassStructure;

public class Book {
    private int id;
    private String name;
    private int pages;
    private String author;
    private String imageUrl;
    private String longDesc;
    private String shortDesc;

    // Constructor, getters, and setters
    public Book(int id, String name, int pages, String author, String imageUrl, String longDesc, String shortDesc) {
        this.id = id;
        this.name = name;
        this.pages = pages;
        this.author = author;
        this.imageUrl = imageUrl;
        this.longDesc = longDesc;
        this.shortDesc = shortDesc;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getPages() { return pages; }
    public String getAuthor() { return author; }
    public String getImageUrl() { return imageUrl; }
    public String getLongDesc() { return longDesc; }
    public String getShortDesc() { return shortDesc; }
}
