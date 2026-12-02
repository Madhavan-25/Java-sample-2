import java.io.*;
import java.util.*;

public class MovieTicket {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        double price = sc.nextDouble();

        double discount;
        double finalPrice;

        if (age < 0) {
            System.out.println("Invalid age");
        }
        else if (age < 5) {
            finalPrice = 0;
            System.out.println("Free Ticket");
            System.out.println(finalPrice);
        }
        else if (age <= 12) {
            discount = price * 50 / 100;
            finalPrice = price - discount;
            System.out.println("Discount: 50%");
            System.out.println(finalPrice);
        }
        else if (age <= 17) {
            discount = price * 25 / 100;
            finalPrice = price - discount;
            System.out.println("Discount: 25%");
            System.out.println(finalPrice);
        }
        else if (age <= 59) {
            finalPrice = price;
            System.out.println("No Discount");
            System.out.println(finalPrice);
        }
        else {
            discount = price * 40 / 100;
            finalPrice = price - discount;
            System.out.println("Discount: 40%");
            System.out.println(finalPrice);
        }
    }
}
