class Solution {
    public void helper(String s, int index,List<String> path ,List<List<String>> result){

        //base case
        if(index == s.length()){
            //add the path to the result and return
            result.add(new ArrayList<>(path));
            return;
        }

        for(int i = index; i < s.length(); i++){
                // Check if the substring s[idx..i] is a palindrome
                if(isPalindrome(s.substring(index, i + 1))){
                path.add(s.substring(index, i + 1));
                helper(s, i + 1, path, result);
                path.remove(path.size() - 1);
            }

        }
    }
    public boolean isPalindrome(String s){

        int st = 0;
        int end = s.length() - 1;

        while(st <= end){
            if(s.charAt(st) != s.charAt(end)) return false;
            st++;
            end--;
        }

        return true; 
    }
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> path = new ArrayList<>();

        helper(s,0,path,result);
        return result;
    }
}