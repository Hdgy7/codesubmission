class Solution {
    public int removeElement(int[] nums, int val) {
        int[] num = new int[nums.length-1];
        int m=0;
        if(nums.length==0) return 0;
        for(int n: nums){
            if(n!=val){
                nums[m]=n;
                m++;
            }
            
        }
        
    return m;   
    }
}