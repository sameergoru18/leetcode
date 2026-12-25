class Solution {
    public int maxi(int i,int buy,int cap,int[] prices,int[][][] dp){

        if(i==prices.length || cap==0){
            return 0;
        }

        if(dp[i][buy][cap]!=-1){
            return dp[i][buy][cap];
        }
        // you can buy or skip
        if(buy==1){
            int b = maxi(i+1,0,cap,prices,dp)-prices[i];
            int skip = maxi(i+1,1,cap,prices,dp);
            return dp[i][buy][cap]=Math.max(b,skip);
        }
        //you can sell or skip
        else{
            int sell = maxi(i+1,1,cap-1,prices,dp)+prices[i];
            int skip = maxi(i+1,0,cap,prices,dp);
            return dp[i][buy][cap]=Math.max(sell,skip);

        }
        
        

    }
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int[][][] dp = new int[n][2][3];
        for(int i=0;i<n;i++){
            for(int j=0;j<2;j++){
                Arrays.fill(dp[i][j],-1);
            }
        }

        return maxi(0,1,2,prices,dp);
        
    }
}