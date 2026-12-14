//prime number or not
//using brute force method

public class Main {

    public static void main(String[] args)
  {

        int n = 7;
        boolean isPrime = true;

        if (n <= 1)
        {
            isPrime = false;
        }

        for (int i = 2; i < n; i++) 
        {

            if (n % i == 0)
            {
                isPrime = false;
                break;
            }
        }

        if (isPrime)
        {
            System.out.println("Prime Number");
        } else 
        {
            System.out.println("Not Prime");
        }
    }
}

//using square root method

public class Main
  {

    public static void main(String[] args) 
    {

        int n = 7;
        boolean isPrime = true;

        if (n <= 1) 
        {
            isPrime = false;
        }

        for (int i = 2; i * i <= n; i++) 
        {

            if (n % i == 0)
            {
                isPrime = false;
                break;
            }
        }

        if (isPrime)
        {
            System.out.println("Prime Number");
        } else
        {
            System.out.println("Not Prime");
        }
    }
}

// printing prime numbers till n
// using brute force method

public class Main
  {

    public static void main(String[] args)
    {

        int n = 10;

        for (int i = 2; i <= n; i++)
          {

            boolean isPrime = true;

            for (int j = 2; j < i; j++)
              {

                if (i % j == 0)
                {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) 
            {
                System.out.print(i + " ");
            }
        }
    }
}

//Optimized Method(Square root method)

public class Main 
{

    static boolean isPrime(int num)
  {

        if (num <= 1) 
        {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(num); i++)
          {

            if (num % i == 0)
            {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args)
  {

        int n = 20;

        for (int i = 2; i <= n; i++) 
        {

            if (isPrime(i)) 
            {
                System.out.print(i + " ");
            }
        }
    }
}

// method of sieve of eratothenesis

public class Main
  {

    public static void main(String[] args) 
    {

        int n = 20;

        boolean[] isPrime = new boolean[n + 1];

        for (int i = 2; i <= n; i++)
          {
            isPrime[i] = true;
        }

        for (int i = 2; i <= n; i++) 
        {

            if (isPrime[i])
            {

                for (int j = 2 * i; j <= n; j += i)
                  {

                    isPrime[j] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++) 
        {
            if (isPrime[i])
            {
                System.out.print(i + " ");
            }
        }
    }
}

// optimized sieve of eratothenesis

public class Main 
{

    public static void main(String[] args)
  {

        int n = 20;

        boolean[] isPrime = new boolean[n + 1];

        for (int i = 2; i <= n; i++)
          {
            isPrime[i] = true;
        }

        for (int i = 2; i * i <= n; i++)
          {

            if (isPrime[i])
            {

                for (int j = i * i; j <= n; j += i) 
                {

                    isPrime[j] = false;
                }
            }
        }

        for (int i = 2; i <= n; i++) 
        {

            if (isPrime[i])
            {
                System.out.print(i + " ");
            }
        }
    }
}
