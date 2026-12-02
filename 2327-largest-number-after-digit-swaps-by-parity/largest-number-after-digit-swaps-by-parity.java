class Solution {
    public int largestInteger(int num) {
        ArrayList<Integer> even = new ArrayList<>();
        ArrayList<Integer> odd = new ArrayList<>();
        int temp = num;
        while(temp != 0){
            int ld = temp % 10;
            if(ld % 2 == 0){
                even.add(ld);
            }
            else{
                odd.add(ld);
            }
            temp = temp / 10;

        }
        Collections.sort(even,Collections.reverseOrder());
        Collections.sort(odd,Collections.reverseOrder());
        int e = 0, o = 0;
        StringBuilder sb = new StringBuilder(String.valueOf(num));
        int ans = 0;
        for(int i = 0; i < sb.length(); i++){
            int dig = sb.charAt(i) - '0';
            if(dig % 2== 0){
                ans = ans*10;
                ans+=even.get(e++);
            }
            else{
                ans = ans*10;
                ans += odd.get(o++);
            }
        }
        return ans;
    }
}