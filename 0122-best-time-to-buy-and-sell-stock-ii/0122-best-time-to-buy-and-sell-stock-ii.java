class Solution {
    public static int find(int[] prices,int ind,int buy,int[][] dp){
        if(ind==prices.length) return 0;
        if(dp[ind][buy]!=-1) return dp[ind][buy];
        int profit;
        if(buy==1){
            int byp=-prices[ind]+find(prices,ind+1,0,dp);
            int nbyp=0+find(prices,ind+1,1,dp);
            profit=Math.max(byp,nbyp);
        }
        else{
            int sell=prices[ind]+find(prices,ind+1,1,dp);
            int ntsell=0+find(prices,ind+1,0,dp);
            profit=Math.max(sell,ntsell);
        }
        return dp[ind][buy]=profit;
    }
    public int maxProfit(int[] prices) {
        int n=prices.length;
        // int profit=0;
        // int min=prices[0];
        // for(int i=0;i<n;i++){
        //     int np=prices[i]-min;
        //     min=Math.min(prices[i],min);
        //     if(np>0){
        //         profit=Math.max(profit,np+profit);
        //         min=prices[i+1];
        //     }
        //     profit=Math.max(profit,np);


        // }
        // return profit;
        int[][] dp=new int[n][2];
        for(int[] row:dp) Arrays.fill(row,-1);
        return find(prices,0,1,dp);
    }
}