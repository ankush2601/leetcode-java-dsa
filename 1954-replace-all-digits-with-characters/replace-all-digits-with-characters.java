class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);
            if(Character.isLetter(ch)){
                sb.append(ch);
            }
            else if(Character.isDigit(ch)){
                char c = sb.charAt(sb.length()-1);
                int num = ch-'0';
                sb.append((char)(c+num));
            }
        }
        return sb.toString(); 
    }
}