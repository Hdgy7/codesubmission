class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> map= new HashMap<>();
        for(int n:nums){
        if(map.containsKey(n)){
            map.put(n,map.get(n)+1);
        }
        else map.put(n,1);
        }
        int max=0;
        int key=0;
        for(Map.Entry<Integer,Integer> mapen : map.entrySet()){
            if(max<mapen.getValue()){
                max=mapen.getValue();
                key=mapen.getKey();
            }
        }
        return key;

    }
}