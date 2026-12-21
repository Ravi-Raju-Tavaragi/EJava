/*
Given a 2D matrix matrix, handle multiple queries of the following type:

Calculate the sum of the elements of matrix inside the rectangle defined by its upper left corner (row1, col1) and lower right corner (row2, col2).
Implement the NumMatrix class:

NumMatrix(int[][] matrix) Initializes the object with the integer matrix matrix.
int sumRegion(int row1, int col1, int row2, int col2) Returns the sum of the elements of matrix inside the rectangle defined by its upper left corner (row1, col1) and lower right corner (row2, col2).
You must design an algorithm where sumRegion works on O(1) time complexity.

Example 1:
Input
["NumMatrix", "sumRegion", "sumRegion", "sumRegion"]
[[[[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]], [2, 1, 4, 3], [1, 1, 2, 2], [1, 2, 2, 4]]
Output
[null, 8, 11, 12]

Explanation
NumMatrix numMatrix = new NumMatrix([[3, 0, 1, 4, 2], [5, 6, 3, 2, 1], [1, 2, 0, 1, 5], [4, 1, 0, 1, 7], [1, 0, 3, 0, 5]]);
numMatrix.sumRegion(2, 1, 4, 3); // return 8 (i.e sum of the red rectangle)
numMatrix.sumRegion(1, 1, 2, 2); // return 11 (i.e sum of the green rectangle)
numMatrix.sumRegion(1, 2, 2, 4); // return 12 (i.e sum of the blue rectangle)
 
Constraints:
m == matrix.length
n == matrix[i].length
1 <= m, n <= 200
-104 <= matrix[i][j] <= 104
0 <= row1 <= row2 < m
0 <= col1 <= col2 < n
At most 104 calls will be made to sumRegion.
*/
package DSAProblems;

public class LeetCode304RangeSum2DQueryImutable
{
     int[][] prefixSum;

    // Constructor
    public LeetCode304RangeSum2DQueryImutable(int[][] matrix) {

        int rows = matrix.length;
        int cols = matrix[0].length;

        prefixSum = new int[rows + 1][cols + 1];

        // Build 2D Prefix Sum Matrix
        for (int row = 1; row <= rows; row++) {

            for (int col = 1; col <= cols; col++) {

                prefixSum[row][col] =
                        matrix[row - 1][col - 1]
                        + prefixSum[row - 1][col]
                        + prefixSum[row][col - 1]
                        - prefixSum[row - 1][col - 1];
            }
        }
    }

    // Calculate sum of a given rectangle
    public int sumRegion(int row1, int col1,
                         int row2, int col2) {

        row1++;
        col1++;
        row2++;
        col2++;

        int totalSum = prefixSum[row2][col2];

        int topSum = prefixSum[row1 - 1][col2];

        int leftSum = prefixSum[row2][col1 - 1];

        int overlapSum = prefixSum[row1 - 1][col1 - 1];

        return totalSum - topSum - leftSum + overlapSum;
    }


    public static void main(String[] args) 
    {
        int[][] matrix = {
                {3, 0, 1, 4, 2},
                {5, 6, 3, 2, 1},
                {1, 2, 0, 1, 5},
                {4, 1, 0, 1, 7},
                {1, 0, 3, 0, 5}
        };

        // Create object
        LeetCode304RangeSum2DQueryImutable numMatrix =
                new LeetCode304RangeSum2DQueryImutable(matrix);

        System.out.println("Sum 1: "
                + numMatrix.sumRegion(2, 1, 4, 3));

        System.out.println("Sum 2: "
                + numMatrix.sumRegion(1, 1, 2, 2));

        System.out.println("Sum 3: "
                + numMatrix.sumRegion(1, 2, 2, 4));
    
    }
    
}
