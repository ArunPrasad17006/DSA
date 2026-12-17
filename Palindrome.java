// Reverse the number using while loop

import java.util.Scanner;

public class Main
  {
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int original = n;
        int reverse = 0;

        while (n > 0)
          {

            int digit = n % 10;

            reverse = reverse * 10 + digit;

            n = n / 10;
        }

        if (original == reverse) 
        {
            System.out.println("Palindrome Number");
        } else
        {
            System.out.println("Not a Palindrome Number");
        }
    }
}

//Using StrinBuilder

import java.util.Scanner;

public class Main 
{
    public static void main(String[] args)
  {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        String original = String.valueOf(n);

        StringBuilder sb = new StringBuilder(original);

        String reverse = sb.reverse().toString();

        if (original.equals(reverse)) 
        {
            System.out.println("Palindrome Number");
        } else 
        {
            System.out.println("Not a Palindrome Number");
        }
    }
}

//Compare first and last digit

import java.util.Scanner;

public class Main
  {
    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        if (n < 0) 
        {
            System.out.println("Not a Palindrome");
            return;
        }

        int divisor = 1;

        while (n / divisor >= 10)
          {
            divisor = divisor * 10;
        }

        boolean isPalindrome = true;

        while (n > 0)
          {

            int first = n / divisor;

            int last = n % 10;

            if (first != last)
            {
                isPalindrome = false;
                break;
            }

            n = (n % divisor) / 10;

            divisor = divisor / 100;
        }

        if (isPalindrome)
        {
            System.out.println("Palindrome Number");
        } else
        {
            System.out.println("Not a Palindrome Number");
        }
    }
}
