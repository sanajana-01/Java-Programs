import java.util.Scanner;
class program6 
{
   public static void main(String A[])
   {
        char ch = '\0';
        Scanner scanner = new  Scanner (System.in);
         
        System.out.println("Enter the Character : ");
        ch = scanner.next().charAt(0);

        DisplayChar(ch);
   } 

   static void DisplayChar(char ch)
   {
        if(ch >= 'a' && ch <= 'z')
        {
            ch =(char)(ch - 32);
            System.out.println(ch);
        }
        else 
        {
            ch = (char)(ch + 32);
            System.out.println(ch);
        }
   }
}
