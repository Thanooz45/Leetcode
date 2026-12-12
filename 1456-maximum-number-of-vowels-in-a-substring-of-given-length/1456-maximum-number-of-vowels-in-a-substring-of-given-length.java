class Solution {
    public static int find(String str){
        int co=0;
        for (int i=0;i<str.length();i++){
            char c=str.charAt(i);
            if ((c=='a') || (c=='e') || (c=='i') || (c=='o') || (c=='u')) co+=1;
        }
        return co;
        
    }
    public static boolean findvc(char c){
        return (c=='a') || (c=='e') || (c=='i') || (c=='o') || (c=='u');
    }
    public int maxVowels(String s, int k) {
        // int len=s.length();
        // int p1=0;
        // int p2=0;
        StringBuilder sb=new StringBuilder(3);
        // int size=0;
        // int vcount=0;
        // int mxc=0;
        // while (p2<len){
        //     char ch=s.charAt(p2);
        //     if(size>k){
        //         if(find(s.charAt(p1))) vcount-=1;
        //         p1+=1;
        //         size=0;
                
        //     }
        //     if(find(ch)){
        //         p2+=1;
        //         vcount+=1;
        //     }
        //     size++;
        //     mxc=Math.max(mxc,vcount);
        // }
        // return mxc;
        int p1=0;
        String stri=s.substring(p1,k);
        int vc=find(stri);
        int mvc=0;
        mvc=Math.max(mvc,vc);
        int l=0;
        for (int i=k;i<s.length();i++){
            char ch=s.charAt(i);
            if(findvc(ch)){
                vc+=1;
            }
            if(findvc(s.charAt(l++))){
                vc-=1;
            }
            mvc=Math.max(mvc,vc);
        }
        return mvc;
    }
}