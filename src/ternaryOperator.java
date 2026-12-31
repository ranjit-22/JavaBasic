public class ternaryOperator {
    public static void main(String[] args) {
        //*The ternary operator (?:) is a conditional operator in Java that is used to make decisions based on a condition.
        //
        //It is a shorter alternative to the if-else statement.
        //
        //It evaluates a condition:
        //- If the condition is true, it returns the first value.
        //- If the condition is false, it returns the second value


        int score = 55;
        int number = 3;
        String passfail = (score >= 40)? "Pass" : "Fail" ;
        String oddeven = (number%2==0)? "Odd" : "Even";

        System.out.println("The result is: " +passfail);
        System.out.println("The given number is: "+oddeven);




    }
}
