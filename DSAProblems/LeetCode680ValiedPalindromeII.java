/*
Given a string s, return true if the s can be palindrome after deleting at most one character from it.
Example 1:
Input: s = "aba"
Output: true

Example 2:
Input: s = "abca"
Output: true
Explanation: You could delete the character 'c'.

Example 3:
Input: s = "abc"
Output: false

Constraints:
1 <= s.length <= 105
s consists of lowercase English letters.
*/

package DSAProblems;
class Solution {

    public boolean validPalindrome(String s) {

        int left = 0;
        int right = s.length() - 1;

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {

                // Option 1: Delete left character
                // Option 2: Delete right character

                return isPalindrome(s, left + 1, right) ||
                       isPalindrome(s, left, right - 1);
            }

            left++;
            right--;
        }

        return true;
    }

    // Helper method to check palindrome
    public boolean isPalindrome(String s, int left, int right) {

        while (left < right) {

            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) 
    {
        Solution obj = new Solution();

        String[] testCases = {
            "aba",
            "abca",
            "abc",
            "a",
            "aa",
            "ab",
            "deeee",
            "raceacar",
            "abcdefedcba",
            "abcde",
            "abbca",
            "aabb",
            "abccbxa",
            "aguokepatgbnvfqmgmlcupuufxoohdfpgjdmysgvhmvffcnqxj",
            "cbbcc"
        };

        for (int i = 0; i < testCases.length; i++) {

            System.out.println(
                "Input: " + testCases[i] +
                " | Output: " + obj.validPalindrome(testCases[i])
            );
        }
        
    }
    
}
