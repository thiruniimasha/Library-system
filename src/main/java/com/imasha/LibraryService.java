package com.imasha;

import java.util.ArrayList;

public class LibraryService {

    private ArrayList<Book> bookList = new ArrayList<>();

    //add book
    public void addBook(Book book){
        bookList.add(book);
        System.out.println("Book added : " + book.getBookName());
    }

   public void showAllBooks(){
        System.out.println("--- Library Book List ---");
        for(Book b : bookList){
            System.out.println("Id: " +b.getBookId() + " | Name: " +b.getBookName());
        }
   }


}
