import java.util.Scanner;
class program5 
{

    public static void main(String A[])
    {
        int iValue = 0, iRepeat = 0;
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter the number: ");
        iValue = scanner.nextInt();

        PrintEven(iValue);

    }
    static void PrintEven(int iNo)
    {
        int iCnt = 0;

        for(iCnt = 1; iCnt <= iNo * 2; iCnt++)
        {
            if(iCnt % 2 == 0)
            {
                System.out.println(iCnt);
            }
        }
    }
}
