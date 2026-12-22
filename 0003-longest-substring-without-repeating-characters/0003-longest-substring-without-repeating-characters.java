class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n=s.length();
        int ml=0;
        int j=0;
        HashSet<Character> hs=new HashSet<>();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            while(hs.contains(ch)){
                hs.remove(s.charAt(j));
                j++;
            }
            hs.add(ch);
            ml=Math.max(ml,i-j+1);
        }
        return ml;
        
    }
}