class Solution {
    public boolean wordPattern(String pattern, String s) {
        HashMap<Character,String> hm2=new HashMap<>();
        int j=0;
        for(int i=0;i<pattern.length();i++){
            String shor = "";
            if(j >= s.length()) {
               return false;
            }
            while(j<=s.length()-1  && s.charAt(j)!=' '){
                shor+=s.charAt(j);
                j++;
            }
            if(!hm2.containsKey(pattern.charAt(i))){
                if(hm2.containsValue(shor)){
                    return false;
                }else{
                hm2.put(pattern.charAt(i),shor);
                }
            }else{
                if(!hm2.get(pattern.charAt(i)).equals(shor)){
                    return false;
                }
            }
            j++;
        }
        if(j<s.length()){
            return false;
        }
        return true;

    }
}