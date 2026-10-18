import java.util.Scanner; // importing Scanner class from java.util package

class program24 {
    public static void main(String A[]) {

        Scanner scanner = null;
        String sName = null;

        scanner = new Scanner(System.in);                   // creating object of Scanner class = naming convention is same asclass name but in small case (s).
        System.out.println("Enter your name : ");
        sName = scanner.next();                             // .next() is used to accept only one word as input. If we want to accept more than one word then we have to use .nextLine() method.
// like if we give an input as : sanjana sanjay relekar but itt prints only one word : " sanjana "
        
        System.out.println("Welcome " + sName);
    }
}
