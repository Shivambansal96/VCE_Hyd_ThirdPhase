import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Solution {
    public int minDeletion(String s, int k) {

        HashMap<Character, Integer> map = new HashMap<>();

        // Count frequency of characters
        for (char c : s.toCharArray()) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        // If distinct characters <= k
        if (map.size() <= k) {
            return 0;
        }

        // Store frequencies
        ArrayList<Integer> freq = new ArrayList<>();

        for (int count : map.values()) {
            freq.add(count);
        }

        // Sort frequencies in ascending order
        Collections.sort(freq);

        int ans = 0;
        int remove = map.size() - k;

        // Delete characters with minimum frequencies
        for (int i = 0; i < remove; i++) {
            ans += freq.get(i);
        }

        return ans;
    }
}