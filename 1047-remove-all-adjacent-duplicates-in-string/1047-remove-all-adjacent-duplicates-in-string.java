class Solution {
    public String removeDuplicates(String s) {
        int n =s.length();
        Stack<Character> st= new Stack<Character>();

        for(int i=0; i<n; i++){
            if(st.empty() || st.peek()!=s.charAt(i)){
                st.push(s.charAt(i));
            }else if(s.charAt(i)==st.peek()){
                st.pop();
            }
        }
      //  StringBulider sb=new StringBulider();
        StringBuilder sb=new StringBuilder();
        
        while(!st.empty()){
            sb.append(st.pop());
        }
       
        return  sb.reverse().toString();
    }
}