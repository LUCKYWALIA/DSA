class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> l=new ArrayList<>();
        backtrack(candidates,l,new ArrayList<>(),target,0);
        return l;
    }
    void backtrack(int [] nums,List<List<Integer>> l,List<Integer> sub,int rem,int idx){
if(rem<0) return;
else if(rem==0) l.add(new ArrayList<>(sub));
else{
    for(int i=idx;i<nums.length;i++){
if(i>idx && nums[i]==nums[i-1]) continue;
sub.add(nums[i]);
backtrack(nums,l,sub,rem-nums[i],i+1);
sub.remove(sub.size()-1);
    }
}
    }
}