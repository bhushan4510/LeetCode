class Solution {
    public boolean isValid(String s) {
        int n=s.length();

        if(n%2!=0) return false;

        Stack<Character> st= new Stack<Character>();
        
        for(int i=0; i<n; i++){
            if(s.charAt(i)=='(' || s.charAt(i)=='[' || s.charAt(i)=='{'){
                st.push(s.charAt(i));
            }else{
                if(st.empty()) return false;
                char top=st.peek();
                if(sameStyl(top,s.charAt(i))){
                    st.pop();
                }else return false;
            }
        }
        return (st.empty());
    }

    static boolean sameStyl(char a, char b){
        if(a=='(' && b==')') return true;
        if(a=='{' && b=='}') return true;
        if(a=='[' && b==']') return true;
         return false;
    }
}