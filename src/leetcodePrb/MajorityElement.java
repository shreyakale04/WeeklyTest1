package leetcodePrb;

import java.util.HashMap;

public class MajorityElement {

    public static int majorityElement(int[] nums) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {

            int count = map.getOrDefault(nums[i], 0);
            
            map.put(nums[i], count+1);
            
            if (count + 1 > nums.length / 2) {
                return nums[i];
            }

        }

        return -1;
    }

    public static void main(String[] args) {

        int[] nums = {2, 2, 1, 1, 1, 2, 2};

        System.out.println("Majority Element = " + majorityElement(nums));
    }
}



