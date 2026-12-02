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

            // Convert negative value into positive
            if(value < 0)
            {
                value = value * -1;
            }

            if(array[value] < 0)
            {
                System.out.print(value + " ");
            }
            else
            {
                array[value] = array[value] * -1;
            }
        }
    }



    public static void main(String[] args) 
    {
        int[] array = {1, 1, 2, 2, 4, 0, 0, 0, 4, 3};
        printDuplicate(array);
        System.out.println();

        findDuplicateUsingBoolean(array);
        System.out.println();

        duplicateWithoutUsingExtraArray(array);

    }
    
}
