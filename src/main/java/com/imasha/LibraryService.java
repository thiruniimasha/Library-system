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

   public int noOfBooks(){
        return bookList.size();
   }

   public Book findBookByName (String name){
        for(Book b : bookList){
            if(b.getBookName().equalsIgnoreCase(name)){
                return b;
            }
        }
        return null;
   }

   public void deleteBook(int id){
        for(int i=0; i<bookList.size(); i++){
            if(bookList.get(i).getBookId() == id){
                bookList.remove(i);
                System.out.println("Book with ID " +id+ " deleted successfully!");
                return;
            }

        }
        System.out.println("Book not found!");
   }


}
