/*
Write a function to find the longest common prefix string amongst an array of strings.
If there is no common prefix, return an empty string "".

Example 1:
Input: strs = ["flower","flow","flight"]
Output: "fl"

Example 2:
Input: strs = ["dog","racecar","car"]
Output: ""
Explanation: There is no common prefix among the input strings.
 
Constraints:
1 <= strs.length <= 200
0 <= strs[i].length <= 200
strs[i] consists of only lowercase English letters if it is non-empty.
*/
package DSAProblems;

public class LeetCode14LongestCommonPrefix
{
    public static String longestCommonPrefix(String[] strs)
    {
        // Take first string as the prefix
        String prefix = strs[0];

        // Compare prefix with remaining strings
        for(int i = 1; i < strs.length; i++)
        {
            // Check whether current string starts with prefix
            while(!strs[i].startsWith(prefix))
            {
                // Remove last character from prefix
                prefix = prefix.substring(0, prefix.length() - 1);

                // If prefix becomes empty
                if(prefix.length() == 0)
                {
                    return "";
                }
            }
        }

        return prefix;
    }

    public static void main(String[] args) 
    {
        String[] strs = {"flower", "flow", "flight"};

        String result = longestCommonPrefix(strs);

        System.out.println("Longest Common Prefix: " + result);
    }
    
}
