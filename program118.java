import java.util.Scanner;

class program118
{
    public static void main(String A[])
    {
        int iValue = 175902;

        System.out.println("Number is : "+iValue); //175902

        System.out.println(iValue % 10);    // 2
        iValue = iValue / 10;               // 17590
        System.out.println("Number is : "+iValue); //17590

        System.out.println(iValue % 10);    // 0
        iValue = iValue / 10;               // 1759
        System.out.println("Number is : "+iValue); //1759
        
        System.out.println(iValue % 10);    // 9
        iValue = iValue / 10;               // 175
        System.out.println("Number is : "+iValue); //175

        System.out.println(iValue % 10);    // 5
        iValue = iValue / 10;               // 17
        System.out.println("Number is : "+iValue); //17

    }
}
