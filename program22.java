import java.util.Scanner; // importing Scanner class from java.util package

class program22 {
    public static void main(String A[]) {
        Scanner scanner = new Scanner(System.in);// creating object of Scanner class = naming convention is same as
                                                 // class name but in small case (s).
        System.out.println("Enter your name : ");
        String sName = scanner.nextLine();
        System.out.println("Welcome " + sName);
    }
}
