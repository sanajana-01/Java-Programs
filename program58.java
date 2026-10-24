import java.util.Scanner;
class program58
{
    public static void main(String A[]) 
    {
        Scanner scanner = new Scanner(System.in);
        int iValue = 0;

        System.out.println("Enter the frequency : ");
        iValue = scanner.nextInt();

        Itteration itteration = new Itteration();
        itteration.display(iValue);
    }
} 

class Itteration
{
    public void display(int iNo)
    {
        int iCounter = 0 ;
        // input filter
        if(iNo <= 0 )
        {
            System.out.println("Invalid Input ");
            return;
        }

        for(iCounter = 1; iCounter <= iNo; iCounter++ )
        {
            System.out.println("Jay Ganesh ...");
        }
    }
}