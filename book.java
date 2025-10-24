package Lab_4;
import java.util.Scanner;
public class book {
    private int book_id;
    private int pages;
    private double price;
    
    public book(){
        book_id=0;
        pages=0;
        price=0.0;
    }
    public book(int book_id, int pages, double price)
    {
        this.book_id=book_id;
        this .pages= pages;
        this. price= price;

    }
    public void get()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Book ID: ");
        book_id=sc.nextInt();
        System.out.println("Enter number of pages: ");
        pages=sc.nextInt();
        System.out.println("Enetr the price: ");
        price=sc.nextDouble();
    }
    public void show()
    {
      System.out.println("Book ID :  " + book_id);
      System.out.println("Number of pages: " + pages);
      System.out.println(" the price :" + price);
    }
    public void set (int book_id, int pages, double price)
    {
        this.book_id=book_id;
        this.pages=pages;
        this.price=price;
    }
    public double getprice()
    {
        return price;
    }
    public static void main(String[]args)
    {
        book b1=new book();
        b1.get();
        b1.show();
        book b2= new book(102, 100, 999.9);
        b2.show();
        b2.set (104,200,1099.9);
        System.out.println("The updated price ");
        b2.show();
    }
}
