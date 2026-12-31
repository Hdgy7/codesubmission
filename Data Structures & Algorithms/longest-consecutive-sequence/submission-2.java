class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0;i<nums.length;i++){
            set.add(nums[i]);

        }
        int max=0;
        for(int sn: set ){
            int j=1;
            if(set.contains(sn-1))
            {
                continue;
            }
            else{
                int k=1;

                while(set.contains(sn+k)){
                    j++;
                    k++;

                }

            }
            if(max<j)max=j;
        }
        return max;
    }
}
