class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()==t.length()){
        HashMap<Character,Integer> ana1= new HashMap<>();
        HashMap<Character,Integer> ana2= new HashMap<>();
        char [] arr=s.toCharArray();
        char [] arr1=t.toCharArray();
        for(int i=0;i<s.length();i++){
            if(ana1.containsKey(arr[i])){
                int m=ana1.get(arr[i]);
                ana1.put(arr[i],m+1);
            }
            else{
                ana1.put(arr[i],1);
            }
            if(ana2.containsKey(arr1[i])){
                int m=ana2.get(arr1[i]);
                ana2.put(arr1[i],m+1);
            }
            else{
                ana2.put(arr1[i],1);
            }
        }
        if(ana1.equals(ana2)) return true;
        else return false;
        }
        return false;
    }
}

