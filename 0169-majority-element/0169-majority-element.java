class Solution {
    public int majorityElement(int[] nums) {
        int n=nums.length;
        int ele=-1;
        int ind=-1;
        int count=0;
        for(int i=0;i<n;i++){
            if(count==0){
                ele=nums[i];
                ind=i;
                count=1;
            }
            else if(nums[i]==ele){
                count++;
            }
            else{
                count--;
            }
        }
        return nums[ind];
    }
}