import java.util.Arrays;

// Given two sorted arrays nums1 and nums2 of size m and n respectively, return the median of the two sorted arrays.

// The overall run time complexity should be O(log (m+n)).

public class Median {
    public static void main(String[] args) {
        int[] nums1 = {1, 3};
        int[] nums2 = {2 , 4};

        int [] mergedArray = new int[nums1.length + nums2.length];
        System.arraycopy(nums1, 0, mergedArray, 0, nums1.length);
        System.arraycopy(nums2, 0, mergedArray, nums1.length, nums2.length);
        Arrays.sort(mergedArray);

        double median;
        int length = mergedArray.length;
        if (length % 2 == 0) {
            median = (mergedArray[length / 2 - 1] + mergedArray[length / 2]) / 2.0;
        } else {
            median = mergedArray[length / 2];
        }

        System.out.println("The median is: " + median);
    }

    private static int ArraySum(int[] nums1) {
        return Arrays.stream(nums1).sum();
    }
}
