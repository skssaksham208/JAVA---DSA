import java.util.ArrayList;
import java.util.List;

public class Permutation {
   public List<List<Integer>> permute(int[] nums){
        List<List<Integer>> res = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(res, new ArrayList<>(), nums, used);
        return res;
    }
    void backtrack(List<List<Integer>> res, List<Integer> temp, int[] nums, boolean[] used){
        if(temp.size()==nums.length){
            res.add(new ArrayList<>(temp));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]) continue;
            temp.add(nums[i]);
            used[i] = true;
            
            backtrack(res, temp, nums, used);
            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
    public static void main(String[] args) {
        Permutation obj = new Permutation();
        int[] nums = {1, 2, 3};

        List<List<Integer>> result = obj.permute(nums);
        System.out.println(result);
    }
}
