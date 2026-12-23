class Solution {
    public String removeDuplicates(String s) {
    Stack<Character> st = new Stack<>();
    char[] arr = s.toCharArray();
    for(char ch : arr){
        if(st.isEmpty()==false && st.peek()==ch){
            st.pop();
        }
            else{
                st.push(ch);
            }
        }
        String res = "";  //res =ac
        while(st.size()>0){
            res = res + st.pop();
        }
        String ans = "";
        for(int i =res.length() - 1;i>=0;i--){
            ans = ans + res.charAt(i);
        }
    return ans;
    }
}