class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> emp= new ArrayList<>();
     HashMap<String,List<String>> map =  new HashMap<>();
       for(String s : strs){
        char[] ch= s.toCharArray();
        Arrays.sort(ch);
        String str= new String(ch);
        map.computeIfAbsent(str,k->new ArrayList<>()).add(s);

       }
       for(List<String>val: map.values()){
        emp.add(val);
       }
       return emp;
    }
}
