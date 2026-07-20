import java.util.Scanner;
public class palindrome{

public static Boolean ispalindrome(int n)
{
    int temp = n;
int rev = 0;

while(n!=0)
{


int digit = n%10;
rev = rev*10+digit;
n/=10;
}
return temp == rev;
}}
public static void main(String args[])
{

 Scanner sc = new Scanner(System.in);
 int number = sc.nextInt();

if(isPalindrome(number))
{

System.out.println("palindrome");
}

else{
System.out.println("not a palindrome");

}
}
}