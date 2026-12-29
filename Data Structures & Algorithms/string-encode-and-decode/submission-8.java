class Solution {

    public String encode(List<String> strs) {
        StringBuilder sb= new StringBuilder();
        for(String s: strs){
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
            
            
        }
        
        String str= new String(sb);
        System.out.println(str);
        return str;
    }

    public List<String> decode(String str) {
        List<String> decode= new ArrayList<>();
        for(int i=0;i<str.length();i++){
            if(Character.isDigit(str.charAt(i))){
                int k=i;
                while(str.charAt(k)!='#'){
                    k++;

                }
                int l= Integer.parseInt(str.substring(i,k));

                StringBuilder sb= new StringBuilder();
                int s=k+1;
                for(int j=s;j<s+l;j++){
                    sb.append(str.charAt(j));
                }
                String listr = new String(sb);
                decode.add(listr);
                i=l+k;
            }
        }
        return decode;
    }
}
