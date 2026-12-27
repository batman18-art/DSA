class Solution {
    public int countSegments(String s) {
        if(s=="") return 0;
        int count=1;
        for(int i=1;i<s.length();i++){
            if(s.charAt(i)==' ' && s.charAt(i-1)!=' '){
                count++;
            }
        }
        if(s.length()!=0 && s.charAt(s.length()-1)==' ') return count-1;
        int j=0;
        if(count==1){
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)!=' '){
                break;
            }else{
                j++;
            }
        }
        }
        if(j==s.length()) return count-1;
        return count;
    }
}