class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result = new ArrayList<>();
        List<String> current = new ArrayList<>();
        backtrack(0,result,current,s);
        return result;
    }
    private boolean isPalindrome(String s, int left , int right){
      while(left<right){
        if(s.charAt(left)!=s.charAt(right)){
            return false;
        }
        left++;
        right--;
        
      }
      return true;
    }
    private void backtrack(int start, List<List<String>> result,List<String> current,String s){
        if(start==s.length()){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int end=start;end<s.length();end++){
            if(isPalindrome(s,start,end)){
                current.add(s.substring(start,end+1));
                backtrack(end+1,result,current,s);
                current.remove(current.size()-1);
            }
        }
    }
}