class Solution {
    public int[] getConcatenation(int[] nums) {
        int n=2*(nums.length);
        int[] ans= new int[n];
        System.arraycopy(nums,0,ans,0,nums.length);
        System.arraycopy(nums,0,ans,nums.length,nums.length);
        
    return ans;
    }
}