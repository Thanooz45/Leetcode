class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Arrays.sort(nums);
        HashMap<Integer,Integer> hmp=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(hmp.isEmpty() || !hmp.containsKey(nums[i])){
                hmp.put(nums[i],i);
            }
            else{
                return true;
            }
            
        }
        return false;
    }
}