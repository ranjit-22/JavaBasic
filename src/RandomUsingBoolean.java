import java.util.Random;
public class RandomUsingBoolean {
    public static void main(String[] args) {
        Random rn = new Random();
        boolean ishead;

        ishead = rn.nextBoolean();

       if(ishead){
            System.out.println("true");
        }
       else{
           System.out.println("false");
       }


    }
}
