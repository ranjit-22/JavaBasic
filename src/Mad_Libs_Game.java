import java.util.Scanner;
public class Mad_Libs_Game {
public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
String adjective1;
String adjective2;
String noun1;
String noun2;
String verb;

    System.out.print("Enter an adjective: " );
    adjective1 = sc.nextLine();
    System.out.print("Enter an adjective again: " );
    adjective2 = sc.nextLine();
    System.out.print("Enter a noun: " );
    noun1 = sc.nextLine();
    System.out.print("Enter again a noun: " );
    noun2 = sc.nextLine();
    System.out.print("Enter  a verb: " );
    verb = sc.nextLine();
//apply: ugly, happy, lana, USA, interesting
    System.out.println ( "The girl is too " +adjective1 + ".So, i didnot like her.");

    System.out.print("Due to my descision, she was not " +adjective2+".");

    System.out.print("But i like her friend " +noun1);

    System.out.print(". She was from " +noun2);
    System.out.print(". Her nature was soo " +verb+"and helpfull");
}

}
