class Solution {
    public String longestCommonPrefix(String[] strs) {
        int k=0;
        if(strs.length==1) return strs[0];
        for(int i=0;i<strs.length-1;i++){
            char[] ch= strs[i].toCharArray();
            char[] ch1= strs[i+1].toCharArray();
            int n;
            if(ch.length<=ch1.length)n=ch.length;
            else n=ch1.length;
            int h=0;
            for(int j=0;j<n;j++){
                if(ch[j]==ch1[j])h++;
                else break;
            }
            if(i<1){
                k=h;
            }
            else{
                if(h<k)k=h;
            }
            h=0;
        }
        StringBuilder s=new StringBuilder();
        char[] c= strs[0].toCharArray();
        for(int i=0;i<k;i++){
            s.append(c[i]);
        }
        String sn=s.toString();
        return sn;
    }
}