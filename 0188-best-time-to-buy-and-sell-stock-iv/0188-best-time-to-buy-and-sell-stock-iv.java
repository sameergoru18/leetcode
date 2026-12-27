class Solution {
    public int maxi(int i,int buy,int j,int[] prices,int[][][] dp,int k){
        if(i==prices.length || j==k){
            return 0;
        }
        if(dp[i][buy][j]!=-1){
            return dp[i][buy][j];
        }
        //allowed to buy or skip
        if(buy==1){
            int b = maxi(i+1,0,j,prices,dp,k)-prices[i];
            int skip = maxi(i+1,1,j,prices,dp,k);
            return dp[i][1][j]=Math.max(b,skip);

        }
        //allowed to sell or skip
        else{
            int sell=maxi(i+1,1,j+1,prices,dp,k)+prices[i];
            int skip = maxi(i+1,0,j,prices,dp,k);
            return dp[i][0][j]=Math.max(sell,skip);
        }

    }
    public int maxProfit(int k, int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][k+1];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }
        return maxi(0,1,0,prices,dp,k);

        
    }
}