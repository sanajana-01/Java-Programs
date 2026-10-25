import java.util.Scanner;

class program123
{
    public static void main(String A[])
    {
        Digit digit = new Digit();

        digit.DisplayDigits(9752);
    }
}

class Digit
{
    public void DisplayDigits(int iValue)

    {
        int iDigit = 0;

        while (iValue != 0)
        {
            iDigit = iValue % 10;
            iValue = iValue / 10;               
            System.out.println(iDigit); 
        }

    }
}
  