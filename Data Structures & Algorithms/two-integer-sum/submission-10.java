class Solution {
    public int[] twoSum(int[] nums, int target) {
    HashMap<Integer,Integer> map=  new HashMap<>();
    int[] value= new int[2];
    for(int i=0;i<nums.length;i++){
        if(map.containsKey(target-nums[i])){
            value[0]=map.get(target-nums[i]);
            value[1]=i;
            return value;
        }
        else{
            map.put(nums[i],i);
        }

    }
    return value;

    }
}
