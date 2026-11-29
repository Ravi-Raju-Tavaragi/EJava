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
    
    public static void main(String[] args) 
    {

        
    }
    
}
