class Solution {
    public int[] twoSum(int[] nums, int target) {
        int[] value = new int[2];
       for(int i=0;i<nums.length;i++){
        for(int j=0;j<nums.length;j++){
            if(nums[i]+nums[j]==target){
                value[0]=j;
                value[1]=i;
                break;
                
            }
        }
       }
       return value; 
    }
}
