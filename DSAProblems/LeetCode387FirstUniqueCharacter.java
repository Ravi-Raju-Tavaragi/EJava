/*
Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.

 

Example 1:

Input: s = "leetcode"

Output: 0

Explanation:

The character 'l' at index 0 is the first character that does not occur at any other index.

Example 2:

Input: s = "loveleetcode"

Output: 2

Example 3:

Input: s = "aabb"

Output: -1

 

Constraints:

1 <= s.length <= 105
s consists of only lowercase English letters.
*/
package DSAProblems;

public class LeetCode387FirstUniqueCharacter
{
    public int firstUniqChar(String s) {

        int[] count = new int[26];

        // Step 1: Count frequency of each character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            count[ch - 'a']++;
        }

        // Step 2: Find the first non-repeating character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (count[ch - 'a'] == 1) {
                return i;
            }
        }

        return -1;
    }


    public static void main(String[] args) 
    {
        
    }
    
}
