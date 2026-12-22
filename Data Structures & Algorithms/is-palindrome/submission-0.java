class Solution {
    public boolean isPalindrome(String s) {
        s=s.replace("?","");
        s=s.replace(" ","");
        s=s.toLowerCase();
        char[] c= s.toCharArray();
        int i=0;
        int k=c.length-1;
        while(i<k){
            if(c[i]!=c[k])return false;
            i++;
            k--;
        }
        return true;
    }
}
