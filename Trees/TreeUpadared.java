package Trees;

public class TreeUpadared
{
    public static int getSum(TreeNode root)
    {
        if(root == null)
            return 0;

        int leftSum = getSum(root.left);
        int rightSum = getSum(root.right);

        int totalSum = root.data + leftSum + rightSum;

        return totalSum;   
    }   


    public static int maxNode(TreeNode root)
    {
        if(root == null)
            return Integer.MIN_VALUE;

        int leftMax = maxNode(root.left);
        int rightMax = maxNode(root.right);

        int max = Math.max(leftMax, rightMax);

        max = Math.max(root.data, max);
        return max;
    }

    public static int minNode(TreeNode root)
    {
        if(root == null)
            return Integer.MAX_VALUE;

        int leftMin = minNode(root.left);
        int rightMin = minNode(root.right);

        int min = Math.min(leftMin, rightMin);

        min = Math.min(root.data, min);
        return min;
    }

    public static int getCountOfNodes(TreeNode root)
    {
        if(root == null)
            return 0;

        int leftSubTreeCount = getCountOfNodes(root.left);
        int rightSubTreeCount =  getCountOfNodes(root.right);

        int myOwnCount = 1;

        int totalCount = myOwnCount + leftSubTreeCount + rightSubTreeCount;
        return totalCount;
    }

    public static int getCodeBadCount(TreeNode root)
    {
        if(root == null) return 0;
        return getCodeBadCount(root.left) + getCodeBadCount(root.right) + 1;
    }

    public static void postOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return ;

        //recurcive call
        postOrderPrintTree(root.left);
        postOrderPrintTree(root.right);
        System.out.print(root.data+" ");
        
    }

    public static void inOrderPrintTree(TreeNode root)
    {
        if(root == null)
            return ;
        
        //recurcive call
        inOrderPrintTree(root.left);
        System.out.print(root.data+" ");
        inOrderPrintTree(root.right);
    }

    public static void main(String[] args) 
    {

        
    }
    
}
