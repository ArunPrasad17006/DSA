//Armstrong  numbers till n
//using brute force method

public class Main
  {

    public static void main(String[] args)
    {

        int n = 500;

        for (int i = 1; i <= n; i++)
          {

            int original = i;
            int temp = i;

      
            int digits = 0;

            while (temp > 0)
              {
                digits++;
                temp = temp / 10;
            }

            temp = i;
            int sum = 0;

            
            while (temp > 0)
              {

                int digit = temp % 10;

                sum += (int) Math.pow(digit, digits);

                temp = temp / 10;
            }

            
            if (sum == original)
            {
                System.out.print(original + " ");
            }
        }
    }
// using seperate method

    public class Main
      {

  
    static boolean isArmstrong(int num)
        {

        int original = num;
        int temp = num;

        
        int digits = 0;

        while (temp > 0)
          {
            digits++;
            temp /= 10;
        }

        temp = num;
        int sum = 0;

        
        while (temp > 0)
          {

            int digit = temp % 10;

            sum += (int) Math.pow(digit, digits);

            temp /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args)
        {

        int n = 500;

        for (int i = 1; i <= n; i++)
          {

            if (isArmstrong(i))
            {
                System.out.print(i + " ");
            }
        }
    }
}

// using loop method (without Math.pow())

    public class Main 
    {

    static boolean isArmstrong(int num)
      {

        int original = num;
        int temp = num;

        int digits = 0;

        
        while (temp > 0)
          {
            digits++;
            temp /= 10;
        }

        temp = num;
        int sum = 0;

        while (temp > 0)
          {

            int digit = temp % 10;

            int power = 1;

          
            for (int j = 1; j <= digits; j++)
              {
                power = power * digit;
            }

            sum += power;

            temp /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args) 
      {

        int n = 500;

        for (int i = 1; i <= n; i++) 
        {

            if (isArmstrong(i))
            {
                System.out.print(i + " ");
            }
        }
    }
}
    
}

//using a precomputed power table

public class Main
  {

    static boolean isArmstrong(int num)
    {

        int original = num;
        int temp = num;

        int digits = 0;

        while (temp > 0)
          {
            digits++;
            temp /= 10;
        }

        int[] powers = new int[10];

        
        for (int i = 0; i <= 9; i++)
          {
            powers[i] = (int) Math.pow(i, digits);
        }

        temp = num;
        int sum = 0;

        while (temp > 0)
          {

            int digit = temp % 10;

            sum += powers[digit];

            temp /= 10;
        }

        return sum == original;
    }

    public static void main(String[] args)
    {

        int n = 500;

        for (int i = 1; i <= n; i++) 
        {

            if (isArmstrong(i))
            {
                System.out.print(i + " ");
            }
        }
    }
}
