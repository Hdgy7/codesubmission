class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Arrays.sort(nums);
        int prev=nums[0];
        int m=1;
        HashSet<Integer> numo = new HashSet<>();
        int[] ar=new int[1];
        if(nums.length==k)return nums;
        if(nums.length<2){
            ar[0]=nums[0];
            return ar;
        }
        for(int i =1;i<nums.length;i++){
            if(prev==nums[i])m++;
            if(prev!=nums[i])m=1;
            if(m>=k)numo.add(nums[i]);
            prev=nums[i];

        }
        int[] arr = new int[numo.size()];
        int s=0;
        for(int o:numo){
            arr[s++]=o;
        }
        return arr;

    }
}
