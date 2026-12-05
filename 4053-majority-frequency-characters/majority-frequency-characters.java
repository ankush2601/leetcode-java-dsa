class Solution {
    public String majorityFrequencyGroup(String s) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Step 1: Calculate frequency
        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        int maxSize = 0;
        int maxFreq = 0;
        String ans = "";

        // Step 2: Try every possible frequency
        for (int i = 1; i <= s.length(); i++) {

            StringBuilder temp = new StringBuilder();

            for (char ch : map.keySet()) {

                if (map.get(ch) == i) {
                    temp.append(ch);
                }
            }

            // Step 3: Update answer
            if (temp.length() > maxSize ||
               (temp.length() == maxSize && i > maxFreq)) {

                maxSize = temp.length();
                maxFreq = i;
                ans = temp.toString();
            }
        }

        return ans;
    }
}