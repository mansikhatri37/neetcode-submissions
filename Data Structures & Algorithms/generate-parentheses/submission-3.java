class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result = new ArrayList<>();
        generateParanthesis(n, result, "", 0, 0);
        return result;
    }

    public void generateParanthesis(int n , List<String> result, String curr, int open, int close){

        //base case : if the current string has 2 * n characters, its a valid combination
        if(curr.length() == 2 * n){
            result.add(curr);
            return;
        }

        //add an opening paranthesis
        if(open < n){
            generateParanthesis(n, result, curr + '(', open + 1, close);
        }

        if(close < open){
            generateParanthesis(n , result, curr + ')', open, close+1);
        }
    }
} 
