package DynamicProgramming;

public class PrintDuplicate
{
    public static void printDuplicate(int array[])
    {
        int array2[] = new int[array.length + 1];

        for(int i = 0; i < array.length; i++)
        {
            int currentValue = array[i];
            array2[currentValue]++;
        }
        
        for(int i = 0; i < array2.length; i++)
        {
            if(array2[i] > 1)
            {
                array2[i] = i;
                System.out.print(array2[i]+" ");
            }
        }

    }

    //without using array
    public static void findDuplicateUsingBoolean(int[] array)
    {
        boolean frequency[] = new boolean[array.length + 1];

        for(int i = 0; i < array.length; i++)
        {
            int value = array[i];

            if(frequency[value] == true)
            {
                System.out.print(value+" ");
            }

            frequency[value] = true;
        }
    }


    public static void main(String[] args) 
    {
        int[] array = {0, 0, 1, 0, 1, 2, 2, 4, 4, 5, 3, 6, 6, 6, 6, 3};
        printDuplicate(array);
        System.out.println();

        findDuplicateUsingBoolean(array);

    }
    
}
