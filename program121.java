import java.util.Scanner;

class program121
{
    public static void main(String A[])
    {
        Digit digit = new Digit();

        digit.DisplayDigits();
    }
}

class Digit
{
    public void DisplayDigits()

    {
        int iValue = 175902;
        while (iValue != 0)
        {
            System.out.println("Digit is : "+(iValue % 10));  
            iValue = iValue / 10;               
            System.out.println("Number is : "+iValue); 
        }

    }
}
 