class Solution {
    public static int trap(int[] arr) {
        // Write your code here...
        int n=arr.length;
        int l=0;
        int r=n-1;
        int maxrw=0;
        int lmax=0;
        int rmax=0;
        while(l<r){
            if(arr[l]<=arr[r]){
                lmax=Math.max(lmax,arr[l]);
                maxrw+=lmax-arr[l];
                l++;
            }
            else{
                rmax=Math.max(rmax,arr[r]);
                maxrw+=rmax-arr[r];
                r--;
            }
            
        }
        return maxrw;
    }
}