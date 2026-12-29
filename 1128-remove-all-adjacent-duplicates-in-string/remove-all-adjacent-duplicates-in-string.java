class Solution {
    public String removeDuplicates(String s) {
        Stack<Character> st=new Stack<>();
        for(int i=0;i<s.length();i++){
            if(st.size()==0) 
            {
                st.push(s.charAt(i));
            }else if(st.peek()==s.charAt(i)){
                st.pop();
            }else{
                st.push(s.charAt(i));
            }  
        }
        String ans="";
        int n=st.size();
         Stack<Character> st1=new Stack<>();
        for(int i=0;i<n;i++){
            st1.push(st.pop());
        }
        for(int i=0;i<n;i++){
            ans+=st1.pop();
        }
        s=ans;
        return s;
    }
}