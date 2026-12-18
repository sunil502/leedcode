class Solution {
    public String reorganizeString(String s) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }
        PriorityQueue<Character> pq = new PriorityQueue<>(
            (a, b) -> freq[b - 'a'] - freq[a - 'a']
        );

        for (int i = 0; i < 26; i++) {
            if (freq[i] > (s.length() + 1) / 2) {
                return "";
            }
            if (freq[i] > 0) {
                pq.offer((char) (i + 'a'));
            }
        }

        StringBuilder result = new StringBuilder();
        while (pq.size() >= 2) {
            char first = pq.poll();
            char second = pq.poll();
            result.append(first);
            result.append(second);

            freq[first - 'a']--;
            freq[second - 'a']--;

            if (freq[first - 'a'] > 0) {
                pq.offer(first);
            }
            if (freq[second - 'a'] > 0) {
                pq.offer(second);
            }
        }

        if (!pq.isEmpty()) {
            result.append(pq.poll());
        }

        return result.toString();
    }
}