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

    //using boolean array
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


    //without using extra array
    public static void duplicateWithoutUsingExtraArray(int[] array)
    {
        for(int i = 0; i < array.length; i++)
        {
            int value = array[i];

            if(array[value] == (array[i] * -1))
            {
                System.out.print(value+" ");
            }
            else
            {
                if(array[value] == (array[i] * -1 * -1))
                {
                    array[value] = array[i] * -1;
                }
                array[value] = array[i] * -1;
            }
        }
    }


    public static void main(String[] args) 
    {
        int[] array = {1, 1, 2, 2, 4, 4, 5, 3, 6, 6, 6, 6, 3};
        printDuplicate(array);
        System.out.println();

        findDuplicateUsingBoolean(array);
        System.out.println();

        duplicateWithoutUsingExtraArray(array);

    }
    
}
