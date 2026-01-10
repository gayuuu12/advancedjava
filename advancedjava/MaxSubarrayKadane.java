package advancedjava;
import java.util.Arrays;

public class MaxSubarrayKadane {
    public static int[] maxSubArraySum(int[] arr) {
    	int maxSum = Integer.MIN_VALUE;
    	int currentSum = 0;
    	int start = 0, end = 0, tempStart = 0;
    	for (int i = 0; i < arr.length; i++) {
    	    currentSum += arr[i];
    	    if (currentSum > maxSum) {
    	        maxSum = currentSum;
    	        start = tempStart;
    	        end = i;
    	    }
    	    if (currentSum < 0) {
    	        currentSum = 0;
    	        tempStart = i + 1;//sliding window increasing
    	    }
    	}
    	return new int[] {maxSum,start,end};
    }
    public static void main(String[] args) {
        int[] arr = {-2, -1, -3, 4, -1, 2, -1};
        System.out.println("Max Subarray Sum (Kadane): "
                + Arrays.toString(maxSubArraySum(arr)));
    }
}
