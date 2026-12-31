
//*Enhanced switch is a modern version of
// switch that uses the arrow operator (->) instead of the colon (:)


public class EnhancedSwitch {
    public static void main(String[] args) {
        String day = "Monday";
        switch (day){

            case "Sunday", "Saturday"
                    -> System.out.println("It is interesting day");
            case "Monday"
                    -> System.out.println("It is gonna be a boring day of week");
            default
                    -> System.out.println("This is average day");



        }



    }
}
