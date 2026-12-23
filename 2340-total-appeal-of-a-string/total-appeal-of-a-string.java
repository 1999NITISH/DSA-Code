
class Solution {
    public long appealSum(String s) {

        int n = s.length();

        int[] lastSeen = new int[26];
        Arrays.fill(lastSeen, -1);

        long total = 0;
        long current = 0;

        for (int i = 0; i < n; i++) {

            char ch = s.charAt(i);
            int index = ch - 'a';

            current += i - lastSeen[index];

            total += current;

            lastSeen[index] = i;
        }

        return total;
    }
}
