import java.util.Scanner;
class program2 
{
    public static void main(String A[])
    {
        int iNo = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the frequency : ");
        iNo = scanner.nextInt();

        Display(iNo);
    }

    static void Display(int iNo)
    {
        int iCnt = 0;
        for (iCnt = 1;  iCnt <= iNo; iCnt++)
        {
            System.out.println("That One Day ...");
        }
    }
}
