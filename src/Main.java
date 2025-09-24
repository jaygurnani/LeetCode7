import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        int[] input = new int[]{1,2,3};
        List<List<Integer>> output = subsets(input);
        System.out.println(output);
    }


    public static List<List<Integer>> output = new ArrayList<>();
    public static List<List<Integer>> subsets(int[] nums) {
        List<Integer> curr = new ArrayList<>();
        backtrack(0, curr, nums, nums.length);
        return output;
    }

    public static void backtrack(int first, List<Integer> curr, int[] nums, int maxN) {
        output.add(new ArrayList<>(curr));

        for(int i = first; i < maxN; i++) {
            curr.add(nums[i]);
            backtrack(i+1, curr, nums, maxN);
            curr.removeLast();
        }
    }
}