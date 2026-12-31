import java.util.Scanner;
public class forLoop1 {
public static void main(String[] args) throws InterruptedException{
    Scanner sc = new Scanner(System.in);
    int max;
    System.out.println("Enter the maximum number of loop ? ");
    max = sc.nextInt();


    for (max = max; max >= 0; max--) {
        System.out.println(max);
        Thread.sleep(1000);

    }
    System.out.println("Happy new year 2027 !");

}

}
