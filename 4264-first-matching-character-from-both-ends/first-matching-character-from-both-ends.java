class Solution {
    public int firstMatchingIndex(String s) {
       // int l = 0, r = s.length()-1;
        // while(l <= r){
        //     if(s.charAt(l) == s.charAt(r)){
        //         return l;
        //     } 
        //     l++;
        //     r--;
        // }
        // return -1;
        
        for(int i = 0; i < s.length()/2+1; i++){
            if(s.charAt(i) == s.charAt(s.length()-i-1)){
                return i;
            }
        }
        return -1;
    }
}