import java.util.Random;
public class RandomClass {
   public static void main(String[] args) {
        Random rn = new Random();  //here we can implement seed vale which always give same result
       int number;

number = rn.nextInt(1,7);  //number can be any among 1,2,3,4,5,6 but never 7
        System.out.println( number );
    }

}
