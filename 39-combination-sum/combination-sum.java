class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        List<Integer> current = new ArrayList<>();
        backtrack(0,candidates,target,current,result);
        return result;

    }
    private void backtrack(int index,int[] candidates,int target,List<Integer> current,List<List<Integer>> result){
        if(index==candidates.length){
            if(target==0){
            result.add(new ArrayList<>(current));
        }
        return;
        }
       if(candidates[index]<=target){
          current.add(candidates[index]);
          backtrack(index,candidates,target-candidates[index],current,result);
          current.remove(current.size()-1);

        }
        backtrack(index+1,candidates,target,current,result);
    }
}