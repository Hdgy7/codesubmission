class Solution {
    public int majorityElement(int[] nums) {
        int c=0,r=0;
        for(int n:nums){
            if(c==0)r=n;
            c+=(r==n) ? 1:-1;
        }
        return r;

    }
}