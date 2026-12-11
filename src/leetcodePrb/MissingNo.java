package leetcodePrb;

public class MissingNo {
	
	 public static int missingNumber(int[] nums) {

	        int n = nums.length;

	        // Step 1: Calculate expected sum
	        int expectedSum = n * (n + 1) / 2;

	        // Step 2: Calculate actual sum
	        int actualSum = 0;

	        for (int i = 0; i < nums.length; i++) {
	        	
	        	actualSum += nums[i];

	            }
	        return expectedSum - actualSum;
	       
	    }

	    public static void main(String[] args) {

	        int[] nums = {3, 0, 1};

	        System.out.println("Missing Number: " + missingNumber(nums));
	    }
}
