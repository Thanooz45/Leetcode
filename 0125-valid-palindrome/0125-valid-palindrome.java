class Solution {
    public boolean isPalindrome(String s) {
        if(s==null || s.length()==0) return true;
        // ArrayList<Character> al=new ArrayList<>();
        String alpha="abcdefghijklmnopqrstuvwxyz1234567890";
        s=s.toLowerCase();
        int n=s.length();
        String newstr="";
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(alpha.indexOf(ch)!=-1){
                newstr+=ch;
            }
        }   
        System.out.println(newstr); 
        int l1=0;
        int r1=newstr.length()-1;
        while(l1<r1){
            if(newstr.charAt(l1) != newstr.charAt(r1)){
                return false;
            }
            l1++;
            r1--;
        }   
        return true;
    }
}