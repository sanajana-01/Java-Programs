import java.util.Scanner; // importing Scanner class from java.util package

class program29 {
    public static void main(String A[]) 
    {
        Scanner scanner = null;
        int iAge = 0;
        float fMarks = 0.0f;                                 
        String sName = null;

        scanner = new Scanner(System.in);                   // creating object of Scanner class = naming convention is same asclass name but in small case (s).
        System.out.println("Enter your name : ");
        sName = scanner.nextLine();                        
         // .next() is used to accept only one word as input. If we want to accept more than one word then we have to use .nextLine() method.
        
        System.out.println("Enter your age : ");
        iAge = scanner.nextInt();                           // .nextInt() is used to accept integer value as input.
        System.err.println("Enter your marks :");
        fMarks = scanner.nextFloat();

        
        System.out.println("Welcome " + sName);
        System.out.println("Your age is : "+ iAge);
        System.out.println("Your marks is : "+fMarks);
    }
}
 

