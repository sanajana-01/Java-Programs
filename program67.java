import java.util.Scanner;

class program67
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
        int iCounter = 0; // Default Value
        iCounter = 1;     // Starting Value

        do
        {
            System.out.println("--------------");
            System.out.println(iCounter + ". Jay Ganesh...");
            System.out.println("--------------");
            iCounter++;

        }while(iCounter <= iNo ); //tail Checking
        
    }
}