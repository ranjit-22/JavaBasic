
import java.util.Scanner;
public class bill{

public static void main(String[] args) {
 Scanner sc = new Scanner(System.in);
  String items;
  double price;
  int num;
  double total;

 System.out.println("What item would you like to buy ?");

 items = sc.nextLine();

 System.out.println("What is the price per item ?");
 price = sc.nextDouble();

 System.out.println("How many would you like to buy");
 num = sc.nextInt();
 System.out.println(" You have bought " +num+ " " +items+".");
 System.out.print("\nYour total bill is: ");
 total= price * num;
 System.out.print("$" +total);
}
}
