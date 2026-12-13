class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> l=new ArrayList<>();
        back(l,new ArrayList<>(),candidates,target,0);
        return l;
    }
    void back(List<List<Integer>> l,List<Integer> temp,int [] nums,int rem,int idx){
if(rem<0) return;
else if(rem==0) l.add(new ArrayList<>(temp));
else{
    for(int i=idx;i<nums.length;i++){
temp.add(nums[i]);
back(l,temp,nums,rem-nums[i],i);
temp.remove(temp.size()-1);
    }
}
    }
}