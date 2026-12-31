import java.util.Scanner;
public class Calculator {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int first;
        int second;
        String type;
        String calculation;

        System.out.println("Enter the type of calculation you want ?");
        type = sc.nextLine();

        System.out.println("Enter first number: ");
        first = sc.nextInt();

        System.out.println("Enter second number: ");
        second = sc.nextInt();




        switch (type) {

            case "addition"
                    -> System.out.println("Result is: " + first + "+" + second + " = " + first + second);
            case "subtraction"
                    -> System.out.println("Result is: " + first + "-" + second + " = " + (first - second));

            case "multiplication"
                    -> System.out.println("Result is: " + first +  "*" + second + " = " + first * second);

            case "division"
                    -> System.out.println("Result is: " + first +  "/" + second + " = " + first / second);

        }
    }
}
