package com.heg.dp.one1Dp;

public class P010_SolvingQuestionsWithBrainpower {

	
	static long mostPoints(int[][] questions) {
		
		int n = questions.length;
		
		long[] dp = new long [ n + 1];
		
		//calculate from right to left
		
		for(int i = n -1 ; i >= 0; i--) {
			
			int points = questions[i][0];
			int brainpower = questions[i][1];
			
			//pick current question
			int nextIndex = i + brainpower + 1;
			
			long pick = points;
			
			if(nextIndex < n) {
				pick += dp[nextIndex];
			}
			
			 // Skip current question
			long notPick = dp[i + 1];
			
			//store maximum points
			dp[i] = Math.max(pick, notPick);
			
		}
		
		return dp[0];
		
	}
	
	public static void main(String[] args) {
		int[][] questions = {
				{ 3, 2 }, 
				{ 4, 3 }, 
				{ 4, 4 }, 
				{ 2, 5 } 
				};
		
		System.out.println(mostPoints(questions));
	}
	
	

}
