// Program to print username with between 4-12 character...
// username mustnot contain space and underscore
import java.util.Scanner;
public class LogicalOperator {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
      String username;

        System.out.print("Enter the username: ");
        username = sc.nextLine();

        if( username.length()<4 && username.length()>12) {
            System.out.println("username must  between 4-12 character ");
        }
        else if ((username.contains(" ")) || (username.contains("_"))) {

            System.out.println("username mustnot contain space and underscore");
        }
        else{
            System.out.println("Wellcome " +username);
        }



sc.close();


    }


}
