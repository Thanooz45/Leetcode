class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n=nums.length;
        int cand1=0;
        int cand2=0;
        int c1=0;
        int c2=0;

        for(int num:nums){
            if(num==cand1) c1++;
            else if (num==cand2) c2++;
            else if(c1==0){
                cand1=num;
                c1=1;
            }
            else if(c2==0){
                cand2=num;
                c2=1;
            }
            else{
                c1--;
                c2--;
            }
        }
        c1=0;
        c2=0;
        for(int num:nums){
            if (num == cand1) c1++;
            else if (num == cand2) c2++;
        }
        List<Integer> res = new ArrayList<>();
        int threshold = nums.length / 3;
        if (c1 > threshold) res.add(cand1);
        if (c2 > threshold) res.add(cand2);
        return res;
    }
}