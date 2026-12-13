class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(); 
        int i= 0; 
        while(i< s.length()){
            char ch = s.charAt(i); 
            sb.append(ch); 
            i++;
            if(i<s.length()){
                sb.append(shift(ch, s.charAt(i)- '0'));
                i++;
            } 
        }
        return sb.toString();
    }
    private char shift(char ch, int i){
        return (char)(ch+i) ; 
    }
}