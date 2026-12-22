class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map= new HashMap<>();
        for(int n:nums){
                if(!map.containsKey(n)){
                        map.put(n,0);
                }
                if(map.containsKey(n)){
                        map.put(n,map.get(n)+1);
                }
        }
        List<int[]> arr= new ArrayList<>();
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
                arr.add(new int[] {entry.getValue(), entry.getKey()});

        }
        arr.sort((a,b) ->b[0] - a[0]);
        int[] arrs=new int[k];
        for(int i=0;i<k;i++){
                arrs[i]=arr.get(i)[1];
        }
        return arrs;
    }
}
