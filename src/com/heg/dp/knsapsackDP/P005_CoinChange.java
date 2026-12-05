package com.heg.dp.knsapsackDP;

public class P005_CoinChange {
	
	static int coinChange(int[] coins, int amount) {
		
		//dp[a] = minimum coins needed to make amount a
		int[] dp = new int[amount + 1];
		
		//A value greater than any possible valid answer
		
		int impossible = amount +1;
		
		//initially, assume every amount is impossible
		for(int i =1; i<= amount; i++) {
			dp[i] = impossible;
		}
		
		//Base case : amount 0 needs 0 coins
		dp[0] = 0;
		
		//Calculate minimum coins for every amount
		
		for(int a =1; a<=amount; a++) {
			
			for(int coin : coins) {
				
				if(coin <= a && dp[a- coin] != impossible) {
					
					dp[a] = Math.min(dp[a], 1 + dp[a-coin]);
					
				}
				
			}
			
		}
		return dp[amount] == impossible ? -1 : dp[amount];
		
	}
	
	public static void main(String[] args) {
		int[] coins = { 1, 2, 5 };
		int   amount = 11;
		
		System.out.println(coinChange(coins,amount));
	}

}
