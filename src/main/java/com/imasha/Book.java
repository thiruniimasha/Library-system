package com.imasha;

public class Book {
    private int bookId;
    private String bookName;
    private int year;
    private int authorid;
    private String description;

    //getter and setter

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public void setBookName(String bookName) {
        this.bookName = bookName;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if(year > 1000 && year <= 2026){
            this.year = year;
        }else{
            System.out.println("Invalid year!");
        }
    }

    public int getAuthorid() {
        return authorid;
    }

    public void setAuthorid(int authorid) {
        this.authorid = authorid;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Book(int bookId, String bookName, int year, int authorid, String description) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.year = year;
        this.authorid = authorid;
        this.description = description;
    }
}
