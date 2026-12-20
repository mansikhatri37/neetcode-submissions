class Solution {
    public List<String> combinations(String[] keypad, String digits, List<String> list) {

        if (digits.length() == 0) {
            return list;
        }

        // Extract current digit from string
        int currNum = digits.charAt(0) - '0';

        // Extract curr choice of the chosen number from keypad
        String currChoice = keypad[currNum];

        List<String> updatedList = new ArrayList<>();

        for (int i = 0; i < currChoice.length(); i++) {
            for (String existing : list) {
                updatedList.add(existing + currChoice.charAt(i));
            }
        }

        return combinations(keypad, digits.substring(1), updatedList);
    }

    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }

        String[] keypad = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        List<String> list = new ArrayList<>();
        list.add(""); // Initialize with an empty string

        return combinations(keypad, digits, list);
    }
}
