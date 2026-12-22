class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> grpana= new HashMap<>();
        for (String s: strs){
            char[] strss=s.toCharArray();
            Arrays.sort(strss);
            String str= new String(strss);
            if(!grpana.containsKey(str)){
                grpana.put(str,new ArrayList<>());
            }
            grpana.get(str).add(s);
        }
        return new ArrayList<>(grpana.values());
    }
}
