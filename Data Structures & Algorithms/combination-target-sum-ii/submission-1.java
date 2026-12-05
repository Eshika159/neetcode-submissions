class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        List<Integer> cur = new ArrayList<>();
        Arrays.sort(candidates);
        backtrack(candidates, target, cur, 0,res,0);
        return res;
    }
     private void backtrack(int[] nums, int target, List<Integer> cur, int i, List<List<Integer>> res , int total){
            if(target == total){
                res.add(new ArrayList<>(cur));
                return;
            }
            if(total > target || i == nums.length){
                return;
            }
            cur.add(nums[i]);
            backtrack(nums, target, cur, i + 1,res, total + nums[i]);
            cur.remove(cur.size() - 1);
            //skip creating same recursion tree combination
           while (i + 1 < nums.length && nums[i] == nums[i + 1]) {
            i++;
        }
            backtrack(nums, target, cur, i + 1,res, total);

    }      
}
