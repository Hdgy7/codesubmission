class Solution {
    public int removeElement(int[] nums, int val) {
        
        int m=0;
        if(nums.length==0) return m;
        int[] num = new int[nums.length-1];
        for(int n: nums){
            if(n!=val){
                nums[m]=n;
                m++;
            }
            
        }
        
    return m;   
    }
}