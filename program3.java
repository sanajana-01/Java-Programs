import java.util.Scanner;
class program3 
{
    public static void main(String A[])
    {
        int iValue = 0;
        boolean bRet = false;
        Scanner scanner = new Scanner (System.in);

        System.out.println("Enter the number :");
        iValue = scanner.nextInt();

       bRet =  Divisible(iValue);
       if(bRet)
       {
            System.out.println(iValue+"is Divisible by 5");
       }
       else
       {
            System.out.println(iValue+"is not Divisible by 5");
       }
    }    


    static boolean Divisible(int iNo)
    {
        if((iNo % 5) == 0)
        {
            return true;
        }
        return false;
    }

}
