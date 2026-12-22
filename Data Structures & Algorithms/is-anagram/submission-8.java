class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())return false;
        HashMap<Character,Integer> map= new HashMap<>();
        for(int i=0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        for(int i=0;i<s.length();i++){
            if(!map.containsKey(t.charAt(i))){
                return false;
            }
            map.put(s.charAt(i),map.get(t.charAt(i))-1);
        }
        for(Map.Entry<Character, Integer> entry : map.entrySet()) {
            
            Integer value = entry.getValue();
            System.out.print(value);
            if (value!=0)return false;
            }
            return true;
    }
}
