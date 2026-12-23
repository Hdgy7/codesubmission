class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        int[] val= new int[k];
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int i=0;i<nums.length;i++)
        {
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        List<int[]> list= new ArrayList();
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            list.add(new int[]{entry.getValue(),entry.getKey()});
        }
        list.sort((a,b)->b[0]-a[0]);
        for(int i=0;i<k ;i++){

            val[i]=list.get(i)[1];
        }
        return val;
    }
}
