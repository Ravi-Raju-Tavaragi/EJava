package DynamicProgramming;

public class FibBottomUp
{
    public static int fibBottomUp(int[] array, int n)
    {
        if(n <= 1)
            return n;

        array[0] = 0;
        array[1] = 1;

        
        for(int i = 2; i <= n; i++)
        {
            array[i] =  array[i - 1] + array[i - 2];
        }

        return array[n];
    }
    public static int climbSteps(int[] array, int steps)
    {
        if(steps <= 1)
            return 1;

        array[0] = 1;
        array[1] = 1;

        
        for(int i = 2; i <= steps; i++)
        {
            array[i] =  array[i - 1] + array[i - 2];
        }

        return array[steps];
    }

    public static void main(String[] args) 
    {
        int array[] = new int[6001];
        int n = 6;
        int stairs = 6000;

        System.out.println(fibBottomUp(array, n));
        System.out.println(climbSteps(array, stairs) + " ways required");
        
    }
    
}
