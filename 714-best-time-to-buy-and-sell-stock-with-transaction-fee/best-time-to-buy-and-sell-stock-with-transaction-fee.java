class Solution {
    public int maxi(int i,int buy,int[] prices,int[][] dp,int fee){
        if(i==prices.length){
            return 0;
        }

        if(dp[i][buy]!=-1) return dp[i][buy];
        //buy or skip
        if(buy==1){

            int b = maxi(i+1,0,prices,dp,fee)-prices[i]-fee;
            int skip = maxi(i+1,1,prices,dp,fee);
            return dp[i][buy]=Math.max(b,skip);

        }
        //sell or skip
        else{
            int sell = maxi(i+1,1,prices,dp,fee)+prices[i];
            int skip=maxi(i+1,0,prices,dp,fee);
            return dp[i][buy]=Math.max(sell,skip);
        }

    }
    public int maxProfit(int[] prices, int fee) {
        int[][] dp = new int[prices.length][2];
        for(int i=0;i<prices.length;i++){
            Arrays.fill(dp[i],-1);
        }
        return maxi(0,1,prices,dp,fee);
        
    }
}