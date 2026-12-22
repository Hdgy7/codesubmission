class Solution {
    public void reverseString(char[] s) {
        int i=0;
        int k=s.length-1;
        while(i<s.length/2)
        {
            
            
                char d=s[i];
                s[i]=s[k];
                s[k]=d;
                i++;
                k--;
            

        }
        for(char c: s)System.out.print(c);
    }
}