import java.util.Scanner;

class program122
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
        int iValue = 9752;
        int iDigit = 0;

        while (iValue != 0)
        {
            iDigit = iValue % 10;
            iValue = iValue / 10;               
            System.out.println(iDigit); 
        }

    }
}
 