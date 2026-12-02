package DynamicProgramming;

public class FibBottomUp
{
    public static int fibBottomUp(int[] array, int n)
    {
        if(n <= 1)
            return 1;

        array[0] = 0;
        array[1] = 1;

        
        for(int i = 2; i <= n; i++)
        {
            array[i] =  array[i - 1] + array[i - 2];
        }

        return array[n];
    }

    public static void main(String[] args) 
    {
        int array[] = new int[7];
        int n = 6;

        System.out.println(fibBottomUp(array, n));
        
    }
    
}
