/*
Given an integer array nums and an integer k, return the k most frequent elements. You may return the answer in any order.

Example 1:
Input: nums = [1,1,1,2,2,3], k = 2
Output: [1,2]

Example 2:
Input: nums = [1], k = 1
Output: [1]

Example 3:
Input: nums = [1,2,1,2,1,2,3,1,3,2], k = 2
Output: [1,2]

Constraints:
1 <= nums.length <= 105
-104 <= nums[i] <= 104
k is in the range [1, the number of unique elements in the array].
It is guaranteed that the answer is unique.
 
Follow up: Your algorithm's time complexity must be better than O(n log n), where n is the array's size.
*/
package DSAProblems;

import java.util.ArrayList;
import java.util.HashMap;

public class LeetCode347TopKFrequentElement
{
    public static int[] topKFrequent(int[] nums, int k)
    {
        // Step 1: Count frequency using HashMap
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++)
        {
            if(map.containsKey(nums[i]))
            {
                map.put(nums[i], map.get(nums[i]) + 1);
            }
            else
            {
                map.put(nums[i], 1);
            }
        }

        // Step 2: Create buckets based on frequency
        ArrayList<Integer>[] buckets =
                new ArrayList[nums.length + 1];

        for(int number : map.keySet())
        {
            int frequency = map.get(number);

            if(buckets[frequency] == null)
            {
                buckets[frequency] = new ArrayList<>();
            }

            buckets[frequency].add(number);
        }

        // Step 3: Collect k most frequent elements
        int[] result = new int[k];
        int index = 0;

        for(int i = buckets.length - 1; i >= 0; i--)
        {
            if(buckets[i] != null)
            {
                for(int number : buckets[i])
                {
                    result[index] = number;
                    index++;

                    if(index == k)
                    {
                        return result;
                    }
                }
            }
        }

        return result;
    }


    public static void main(String[] args) 
    {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int k = 2;

        int[] result = topKFrequent(nums, k);

        System.out.println("Top " + k + " frequent elements:");

        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
