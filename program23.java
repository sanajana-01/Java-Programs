import java.util.Scanner; // importing Scanner class from java.util package

class program23 {
    public static void main(String A[]) {
        Scanner scanner = null;
        String sName = null;

        scanner = new Scanner(System.in);// creating object of Scanner class = naming convention is same asclass name but in small case (s).
        System.out.println("Enter your name : ");
        sName = scanner.nextLine();
        System.out.println("Welcome " + sName);
    }
}
