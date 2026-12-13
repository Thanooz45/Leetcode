class Solution {
    public String replaceDigits(String s) {
        int n=s.length();
        StringBuilder sb=new StringBuilder();

        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(i%2!=0){
                int val=ch-'0';
                sb.append((char)(s.charAt(i-1)+val));

            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}