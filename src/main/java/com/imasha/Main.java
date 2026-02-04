package com.imasha;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        LibraryService myLibrary = new LibraryService();

        Book book1 = new Book(1, "Madol Duwa", 1947, 10, "Classic Sinhala Novel");
        Book book2 = new Book(2, "Gamperaliya", 1944, 10, "Another Classic");

        myLibrary.addBook(book1);
        myLibrary.addBook(book2);

        myLibrary.showAllBooks();

        Book found = myLibrary.findBookByName("Harry Potter");
        if(found != null){
            System.out.println("Book Found: "+ found.getBookName());
        }else{
            System.out.println("Sorry, book not found!");
        }
    }

}