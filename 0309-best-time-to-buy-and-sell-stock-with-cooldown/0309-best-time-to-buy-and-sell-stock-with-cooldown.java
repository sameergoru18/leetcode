class Solution {
    public int maxi(int i,int buy,int[] prices,int[][] dp){

        if(i>=prices.length){
            return 0;
        }
        if(dp[i][buy]!=-1) return dp[i][buy];
        if(buy==1){
            int b = maxi(i+1,0,prices,dp)-prices[i];
            int skip = maxi(i+1,1,prices,dp);
            return dp[i][buy]=Math.max(b,skip);
        }
        else{
            int sell = maxi(i+2,1,prices,dp)+prices[i];
            int skip = maxi(i+1,0,prices,dp);
            return dp[i][buy]=Math.max(sell,skip);
        }
    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][] dp = new int[n][2];
        for(int i=0;i<n;i++){
            Arrays.fill(dp[i],-1);
        }
        return maxi(0,1,prices,dp);
        
    }
}