package LeetCode;

import java.util.ArrayList;

public class CountElementsWithHighestFrequency {
	
    public static int maxFrequencyElements(int[] nums) {

        ArrayList <Integer> frequencies = new ArrayList<>();
        int max_frequency = 1;

        for (int i = 0; i < nums.length; i++) {
            int cur_frequency = 1;
            for (int j = i+1; j < nums.length; j++) {
                
                if (nums[i] == nums[j]) {
                    cur_frequency++;
                }
            }

            max_frequency = cur_frequency > max_frequency ? cur_frequency : max_frequency;

            frequencies.add(cur_frequency);
        }

        final int max = max_frequency;

        int count = (int)frequencies.stream().filter(e -> e == max ).count();

        return max*count;    
    }

    public static void main(String[] args) {
        
        int [] nums = {1,2,3,4,5};

        System.out.println(maxFrequencyElements(nums));
    }

}
