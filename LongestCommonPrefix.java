package LeetCode;

import java.util.Arrays;

public class LongestCommonPrefix {


    public static String longestCommonPrefix(String[] strs) {


        String prefix = strs[0];
        String new_prefix = "";
        int smallest_size = strs[0].length();

        for (int i = 1; i < strs.length; i++) {
            if (smallest_size > strs[i].length()) {
                smallest_size = strs[i].length();
            }
        }

        if (strs[0].length() == 0) {
                return "";
            }

        for (int i = 1; i < strs.length; i++) {

            if (strs[i].length() == 0) {
                return "";
            }

            for (int j = 0; j < smallest_size && j < prefix.length(); j++) {
                // System.out.println(prefix);
                // System.out.println(new_prefix);
                if (prefix.length() > 0 && prefix.charAt(j) != strs[i].charAt(j)) {
                    break;
                }

                new_prefix += prefix.charAt(j);
            }
            prefix = new_prefix;
            new_prefix = "";
        }
        
        return prefix;
        }


    

    public static void main(String[] args) {

        String[] array = {"abca","aba","aaab"};
        // String[] array = {"ca","c","bba","bacb","bcb"};

        System.out.println(longestCommonPrefix(array));
        
    }
}
