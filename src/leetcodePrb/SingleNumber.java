package leetcodePrb;

public class SingleNumber {
	
	public static int singleNum(int[]nums){
		
		int result = 0;
		
		for(int i = 0; i < nums.length; i++){
			
			result = result ^ nums[i];
		}
		
		return result;
	}

	public static void main(String[] args) {
		
	        int[] nums = {4, 1, 2, 1, 2};

	        int answer = singleNum(nums);

	        System.out.println("Single Number: " + answer);
	    }

	}


