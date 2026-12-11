import java.util.HashMap;

public class Anagram
{
    public static boolean isAnagram(String str1, String str2)
    {
        HashMap<Character, Integer> str1Map = new HashMap<>();
        //HashMap<Character, Integer> str2Map = new HashMap<>();

        boolean isanagram = true; // asume +ve result write code for negative test cases

        for(int i = 0; i < str1.length(); i++)
        {
            Character ch = str1.charAt(i);

            if(str1Map.containsKey(ch))
            {
                Integer count = str1Map.get(ch);
                count++;
                str1Map.put(ch, count);
            }
            else
            {
                str1Map.put(ch, 1);
            }
        }

        for(Character ch : str1Map.keySet())
        {
            System.out.println(ch + " " + str1Map.get(ch));
        }

        for(int i = 0; i < str2.length(); i++)
        {
            Character ch = str2.charAt(i);
            if(!(str1Map.containsKey(ch)))
            {
                isanagram = false;
                break;
            }
            else
            {
                Integer count = str1Map.get(ch);
                count--;
                str1Map.put(ch, count);
            }
        }

        System.out.println();
        for(Character ch : str1Map.keySet())
        {
            System.out.println(ch + " " + str1Map.get(ch));
        }
        
        for(Character ch : str1Map.keySet())
        {
            Integer count = str1Map.get(ch);
            if(count != 0)
            {
                isanagram = false;
                return isanagram;
            }
        }



      /*System.out.println();
        //This is creating second hashmap
        for(int i = 0; i < str2.length(); i++)
        {
            Character ch = str2.charAt(i);

            if(str2Map.containsKey(ch))
            {
                Integer count = str2Map.get(ch);
                count++;
                str2Map.put(ch, count);
            }
            else
            {
                str2Map.put(ch, 1);
            }
        }

        for(Character ch : str2Map.keySet())
        {
            System.out.println(ch + " " + str2Map.get(ch));
        }*/

        return isanagram;

    }




    public static void main(String[] args) 
    {
        String str1 = "algo";
        String str2 = "ogla";

        boolean result = isAnagram(str1, str2);
        System.out.println("Is Anagram : "+result);

        System.out.println();
        String str3 = "algo";
        String str4 = "oogl";

        boolean result1 = isAnagram(str3, str4);
        System.out.println("Is Anagram : "+result1);
    }
    
}
