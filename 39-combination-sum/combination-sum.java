
import java.util.*;

class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();

        solve(0, candidates, target, temp, ans);

        return ans;
    }

    void solve(int index, int[] arr, int target,
               List<Integer> temp, List<List<Integer>> ans) {

        if (index == arr.length) {
            if (target == 0) {
                ans.add(new ArrayList<>(temp));
            }
            return;
        }

        // Take the element
        if (arr[index] <= target) {
            temp.add(arr[index]);

            solve(index, arr, target - arr[index], temp, ans);

            temp.remove(temp.size() - 1);
        }

        // Not take the element
        solve(index + 1, arr, target, temp, ans);
    }
}
