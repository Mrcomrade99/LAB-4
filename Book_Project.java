package Lab_4;
import java.util.Scanner;

public class Book_Project {
    // Data members
    private int bookId;
    private int pages;
    private double price;

    // Method to input values from user
    public void get() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Book ID: ");
        bookId = sc.nextInt();
        System.out.print("Enter number of Pages: ");
        pages = sc.nextInt();
        System.out.print("Enter Price: ");
        price = sc.nextDouble();
    }

    // Method to set values using parameters
    public void set(int bId, int pgs, double pr) {
        bookId = bId;
        pages = pgs;
        price = pr;
    }

    // Method to display values
    public void show() {
        System.out.println("Book ID: " + bookId);
        System.out.println("Pages: " + pages);
        System.out.println("Price: " + price);
    }

    // Method to return the price
    public double getPrice() {
        return price;
    }

    // Main method to test the class
    public static void main(String[] args) {
        Book_Project b1 = new  Book_Project();

        System.out.println("Enter book details using get() method:");
        b1.get();

        System.out.println("\nBook details are:");
        b1.show();

        System.out.println("\nSetting new values using set() method...");
        b1.set(102, 350, 799.50);

        System.out.println("Updated book details:");
        b1.show();

        System.out.println("\nPrice of the book is: " + b1.getPrice());
    }
}