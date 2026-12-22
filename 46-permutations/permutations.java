class Solution {
List<List<Integer>> result = new ArrayList<>();

void ravan(int nums[], List<Integer> temp, boolean used[]) {

    if(temp.size() == nums.length) {
        result.add(new ArrayList<>(temp));
        return;
    }

    for(int i = 0; i < nums.length; i++) {

        if(used[i] == false) {

            temp.add(nums[i]);
            used[i] = true;

            ravan(nums, temp, used);

            temp.remove(temp.size() - 1);
            used[i] = false;
        }
    }
}

public List<List<Integer>> permute(int[] nums) {

    boolean used[] = new boolean[nums.length];

    ravan(nums, new ArrayList<>(), used);

    return result;
}


}
