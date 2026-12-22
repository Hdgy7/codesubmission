class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String,List<String>> str = new HashMap<>();
        for(String s: strs){
            char[] st = s.toCharArray();
            int freq[]= new int[26];
            for( char c:st){
                freq[c -'a']++;
            }
            StringBuilder key = new StringBuilder();
            for(int i=0;i<26;i++){
                key.append("#").append(freq[i]);
            }
            String stt= key.toString();
            if(!str.containsKey(stt)){
                str.put(stt, new ArrayList<>());
            }
            str.get(stt).add(s);
        }
        return new ArrayList<>(str.values());
    }
}
