
class Solution {
    public List<Integer> partitionLabels(String s) {

        List<Integer> ans = new ArrayList<>();

        HashMap<Character, int[]> map = new HashMap<>();

        // Store first and last occurrence of each character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                map.get(ch)[1] = i;
            } else {
                map.put(ch, new int[]{i, i});
            }
        }

        // Convert map entries into a list
        List<Map.Entry<Character, int[]>> entries =
            new ArrayList<>(map.entrySet());

        // Sort by starting index
        entries.sort((a, b) ->
            Integer.compare(a.getValue()[0], b.getValue()[0]));

        // Extract intervals
        ArrayList<int[]> intervals = new ArrayList<>();

        for (var entry : entries) {
            intervals.add(entry.getValue());
        }

        // Merge overlapping intervals
        int low = intervals.get(0)[0];
        int high = intervals.get(0)[1];

        for (int i = 1; i < intervals.size(); i++) {

            int[] curr = intervals.get(i);

            if (curr[0] <= high) {
                high = Math.max(high, curr[1]);
            } else {
                ans.add(high - low + 1);

                low = curr[0];
                high = curr[1];
            }
        }

        ans.add(high - low + 1);

        return ans;
    }
}
