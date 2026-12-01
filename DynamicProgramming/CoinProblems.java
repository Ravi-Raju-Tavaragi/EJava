package DynamicProgramming;

public class CoinProblems
{
    public static int coinRecursiveHelper(int[] coins, int amount) 
    {
        if (amount == 0) 
        {
            return 0;
        }

        if (amount < 0) 
        {
            return -1;
        }

        int fewestCoins = -1;
        for (int coin : coins) 
        {
            int coinsForRest = coinRecursiveHelper(coins, amount - coin);
            if (coinsForRest != -1) 
            {
                int coinsIfLastIsThis = coinsForRest + 1;
                fewestCoins = Math.min(fewestCoins, coinsIfLastIsThis);
            }
        }
        return fewestCoins;
    }

    public static void main(String[] args) 
    {
        int[] coins = {1, 3, 4};
        int amount = 5;   

        int result = coinRecursiveHelper(coins, amount);
        System.out.println(result);
    }
    
}
