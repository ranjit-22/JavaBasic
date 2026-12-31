import java.util.Scanner;
public class conditional1 {
  public static void main(String args[]) {

      Scanner sc = new Scanner(System.in);
      String name;
      int age;
      Boolean isStudent;

      System.out.println("Enter your name ?");
      name = sc.nextLine();

      System.out.println("Enter your age ?");
      age = sc.nextInt();

      System.out.println("Are you a student (True/False");
      isStudent = sc.nextBoolean();



      if (name.isEmpty()) {
          System.out.println("You have not entered name. ");
          }

      else{
              System.out.println("Hello " + name+ " 🙂");
          }

      if(age < 18 ) {
          System.out.println("you are a minor");
      }
          else if( age >= 18 & age < 60){
              System.out.println("You are an adult");
          }
      else{
          System.out.println("you are senior");
      }
      if(isStudent){
          System.out.println("you are a student");
      }
      else{
          System.out.println("you are not a student");
      }
      }
  }

