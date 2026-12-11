//Method 1- Using for loop
public class Fibonacci {
    public static void main(String[] args)
  {

        int n = 7;
        int a = 0;
        int b = 1;

        for (int i = 0; i < n; i++) 
        {

            System.out.println(a + " ");

            int c = a + b;
            a = b;
            b = c;
        }
    }
}

//method 2- Using recursion

public class Fibonacci
  {

    static int fibonacci(int n)
    {

        if (n <= 1)
        {
            return n;
        }

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args)
    {

        int n = 7;

        for (int i = 0; i < n; i++)
          {
            System.out.print(fibonacci(i) + " ");
        }
    }
}

//Method 3- Using Dynamic Programming(Memoization)

public class Fibonacci 
{

    static int fibonacci(int n, int[] dp)
  {

        if (n <= 1) {
            return n;
        }

        if (dp[n] != -1) 
        {
            return dp[n];
        }

        dp[n] = fibonacci(n - 1, dp)
              + fibonacci(n - 2, dp);

        return dp[n];
    }

    public static void main(String[] args)
  {

        int n = 7;

        int[] dp = new int[n];
        Arrays.fill(dp, -1);

        for (int i = 0; i < n; i++)
          {
            System.out.print(fibonacci(i, dp) + " ");
        }
    }
}
