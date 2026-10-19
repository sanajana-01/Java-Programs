//Approach 3 👍

import java.util.Scanner;

class program39 {
    public static void main(String A[]) {
        Scanner scanner = null;
        Arithematic arithematic = null; // reference
        int iValue1 = 0, iValue2 = 0, iResult = 0;

        scanner = new Scanner(System.in);
        System.out.println("Enter first number :");
        iValue1 = scanner.nextInt();
        System.out.println("Enter Second number :");
        iValue2 = scanner.nextInt();

        arithematic = new Arithematic(); // object
        iResult = arithematic.Addition(iValue1, iValue2);

        System.out.println("Addition is : " + iResult);  //println() moves to a new line after printing its own content, not before printing it.
    }
}

class Arithematic // if we write this class first then it may give an a error: can't find main(String[]) method in class: Arithmatic thats whay we written this class at end
{
    public int Addition(int iNo1, int iNo2) {
        int iAns = 0;
        iAns = iNo1 + iNo2;
        return iAns;
    }
}