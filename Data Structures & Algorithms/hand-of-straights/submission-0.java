
class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {

        if (hand.length % groupSize != 0) {
            return false;
        }

        TreeMap<Integer, Integer> map = new TreeMap<>();

        for (int i = 0; i < hand.length; i++) {
            int curr = hand[i];

            map.put(curr, map.getOrDefault(curr, 0) + 1);
        }

        while (!map.isEmpty()) {

            int first = map.firstKey();

            for (int i = 0; i < groupSize; i++) {

                int card = first + i;

                if (!map.containsKey(card)) {
                    return false;
                }

                int freq = map.get(card);

                if (freq == 1) {
                    map.remove(card);
                } else {
                    map.put(card, freq - 1);
                }
            }
        }

        return true;
    }
}
