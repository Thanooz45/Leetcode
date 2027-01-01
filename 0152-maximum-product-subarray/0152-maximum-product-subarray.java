class Solution {
    public int maxProduct(int[] nums) {

        int n=nums.length;
        int lp=1;
        int rp=1;
        int l=0;
        int r=n-1;
        int maxprod=Integer.MIN_VALUE;
        while(l<n && r>=0){
            if(lp==0) lp=1;
            if(rp==0) rp=1;
            lp=lp*nums[l];
            rp=rp*nums[r];

            maxprod=Math.max(maxprod,Math.max(lp,rp));
            l++;
            r--;

        }
        return maxprod;
        
    }
}