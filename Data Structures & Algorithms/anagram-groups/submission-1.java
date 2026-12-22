class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> str = new HashMap<>();
        for(String s: strs){
            char[] st= s.toCharArray();
            Arrays.sort(st);
            String strn= new String(st);
            if(!str.containsKey(strn)){
                str.put(strn,new ArrayList<>());
            }
            str.get(strn).add(s);
        }
        return new ArrayList<>(str.values());
    }
}
