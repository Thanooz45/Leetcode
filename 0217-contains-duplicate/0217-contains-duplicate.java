class Solution {
    public boolean containsDuplicate(int[] nums) {
        // Arrays.sort(nums);
        // HashMap<Integer,Integer> hmp=new HashMap<>();
        HashSet<Integer> set=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            if(!set.add(nums[i])){
                return true;
            }
            
        }
        return false;
    }
}