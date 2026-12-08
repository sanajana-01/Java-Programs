import java.util.Scanner;
class program1 
{
    public static void main(String A[])
    {
        int iValue1 = 0, iValue2 = 0, iRet = 0;
        Scanner scanner = new Scanner (System.in);

        System.out.println("Enter 1st Number :");
        iValue1 = scanner.nextInt();

        System.out.println("Enter 2nd Number :");
        iValue2 = scanner.nextInt();

        iRet = Addition (iValue1, iValue2);
        System.out.println("Additon is : "+iRet);
    }
    static int Addition(int iNo1, int iNo2)
    {
        int iResult = 0;
        iResult = iNo1 + iNo2;
        return iResult; 
    }
}
