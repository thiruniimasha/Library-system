package com.imasha;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        LibraryService myLibrary = new LibraryService();

        Book book1 = new Book(1, "Madol Duwa", 1947, 10, "Classic Sinhala Novel");
        Book book2 = new Book(2, "Gamperaliya", 1944, 10, "Another Classic");

        myLibrary.addBook(book1);
        myLibrary.addBook(book2);



        Book found = myLibrary.findBookByName("Harry Potter");
        if(found != null){
            System.out.println("Book Found: "+ found.getBookName());
        }else{
            System.out.println("Sorry, book not found!");
        }

        Scanner input = new Scanner(System.in);
        int choice = -1;
        while(choice != 0){
            System.out.println("\nEnter Book Details:");

            System.out.print("Enter Book ID: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Enter Book Name: ");
            String name = input.nextLine();

            System.out.print("Enter Author ID: ");
            int authorId = input.nextInt();

            System.out.print("Enter Year: ");
            int year = input.nextInt();
            input.nextLine();

            System.out.print("Enter Description: ");
            String desc = input.nextLine();


            Book userBook = new Book(id, name, authorId, year, desc);
            myLibrary.addBook(userBook);

            System.out.println("Do you add new book, press 1. Or else press 0");
            choice = input.nextInt();

        }

        myLibrary.showAllBooks();
    }

}