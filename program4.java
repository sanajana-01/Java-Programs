import java.util.Scanner;
class program4 
{
    public static void main(String A[])
    {
        int iNo = 0, iRepeat = 0;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the number to print: ");
        iNo = scanner.nextInt();

        System.out.println("Enter the Frequency : ");
        iRepeat = scanner.nextInt();

        Display(iNo, iRepeat);
    }
    static void Display(int iNo, int iRepeat)
    {
        int iCnt = 0;
        for (iCnt = 1;  iCnt <= iRepeat; iCnt++)
        {
            System.out.println(iNo);
        }
    }

}
