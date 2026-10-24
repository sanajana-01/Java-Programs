import java.util.Scanner;

class program62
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
        int iCounter = 0;
        

        for(iCounter = 1; iCounter <= iNo; iCounter++ )
        {
            System.out.println("--------------");
            System.out.println(iCounter + ". Jay Ganesh...");
            System.out.println("--------------");
        }
    }
}