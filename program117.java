import java.util.Scanner;

class program117
{
    public static void main(String A[])
    {
        int iValue = 7592;

        System.out.println("Number is : "+iValue); //7592

        System.out.println(iValue % 10);    // 2
        iValue = iValue / 10;               // 759
        System.out.println("Number is : "+iValue); //759

        System.out.println(iValue % 10);    // 9
        iValue = iValue / 10;               // 75
        System.out.println("Number is : "+iValue); //75
        
        System.out.println(iValue % 10);    // 5
        iValue = iValue / 10;               // 7
        System.out.println("Number is : "+iValue); //7

        System.out.println(iValue % 10);    // 7
        iValue = iValue / 10;               // 0
        System.out.println("Number is : "+iValue); //0


    }
}