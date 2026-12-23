class Solution {
    public int minLengthAfterRemovals(String s) {
    Stack<Character> st = new Stack<>();
    char[] arr = s.toCharArray();
    for(char ch : arr){
        if(st.isEmpty()== false && st.peek()!=ch){
               st.pop();
        }
        else{
             st.push(ch);
        }
    }
    return st.size();
    }
}