// class Solution {
//     public String resultingString(String s) {
//         Deque<Character> stack = new ArrayDeque<>();
//         for(char ch : s.toCharArray()){
//             if(!stack.isEmpty() ){
//                 int curr = ch - 'a'; 
//                 int prev = stack.peek()- 'a';  
//                 if(Math.abs(curr-prev) == 1 || (curr == 0 && prev == 25) || (curr == 25 && prev == 0)) {
//                     stack.pop(); 
//                 }
//                 else{
//                     stack.push(ch);
//                 }
//             }
//             else{
//                 stack.push(ch); 
//             }
//         }
//         StringBuilder sb = new StringBuilder(); 
//         while(!stack.isEmpty()){
//             sb.append(stack.pollLast()); 
//         }
//         return sb.toString(); 
//     }
// }

class Solution {
    public String resultingString(String s) {
       char[]st=new char[s.length()];
       int top=-1;
       for(char a:s.toCharArray()){
        if(top>=0 && (Math.abs(a-st[top])==1 || Math.abs(a-st[top])==25)){
            top--;
        }
        else{
            st[++top]=a;
        }
       }
       return new  String(st,0,top+1);
    }
}