import java.util.Scanner;
class program7
{
    public static void main(String A[])
    {
        int iNo = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the Number : ");
        iNo = scanner.nextInt();

        Display(iNo);
    }

    static void Display(int no)
    {
        int iCnt = 0;
        for(iCnt = (no * -1); iCnt <= no; iCnt++)
        {
            System.out.printf("%d\t",iCnt);
        }
    }
}
