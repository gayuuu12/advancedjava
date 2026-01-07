package advancedjava;




public class Coin {

    public static int minCoinsRecursive(int[] coins, int V) {

        if (V == 0) return 0;

        int res = Integer.MAX_VALUE;




        for (int coin : coins) {

            if (coin <= V) {

                int subRes = minCoinsRecursive(coins, V - coin);

                if (subRes != Integer.MAX_VALUE) {

                    res = Math.min(res, subRes + 1);

                }

            }

        }

        return res;

    }

	public static void main(String[] args) {

		int[] coins = {9,6,5,1};

        int V = 11;




//        System.out.println("");

        System.out.println(minCoinsRecursive(coins, V));

 	}

}