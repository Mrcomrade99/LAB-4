package Lab_4;
import java.util.Scanner;
class Result {
    int rollNo;
    String name;
    int[] marks = new int[3]; 

    public void input() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Roll No: ");
        rollNo = sc.nextInt();
        sc.nextLine(); 
        System.out.print("Enter Name: ");
        name = sc.nextLine();
        System.out.println("Enter marks for 3 subjects:");
        for (int i = 0; i < 3; i++) {
            System.out.print("Subject " + (i + 1) + ": ");
            marks[i] = sc.nextInt();
        }
    }
    public void show() {
        System.out.println("\nStudent Details:");
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Marks:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Subject " + (i + 1) + ": " + marks[i]);
        }
    }
    public int total() {
        int sum = 0;
        for (int mark : marks) {
            sum += mark;
        }
        return sum;
    }
    public double avg() {
        return total() / 3.0;
    }
}
 class Main {
    public static void main(String[] args) {
        Result student = new Result();
        student.input();
        student.show();
        System.out.println("Total Marks: " + student.total());
        System.out.println("Average Marks: " + student.avg());
    }
}