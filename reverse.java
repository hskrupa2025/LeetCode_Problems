import java.util.Scanner;

Public class Reverse{

public static void Main(String args[])
{
Scanner s = new Scanner(System.in);
int rev = 0;

while(n!=0)
{
   int rem = n%10;
   rev = rev/10+rem;
   n = n/10;
}
System.out.println("rever of number is:"rev);



}
}