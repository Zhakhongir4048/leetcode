package com.lessons.leetcode.two_pointers;

/**
 * Ready
 * <a href="https://leetcode.com/problems/valid-palindrome/description/">...</a>
 */
public class ValidPalindrome125 {

    public boolean isPalindrome(String s) {
        char[] ar = s.toCharArray();

        int left = 0;
        int right = ar.length - 1;

        while (left <= right) {
            if (!isLetterOrDigit(ar[left])) {
                left++;
                continue;
            }
            if (!isLetterOrDigit(ar[right])) {
                right--;
                continue;
            }
            if (toLowerCase(ar[left]) != toLowerCase(ar[right])) return false;
            left++;
            right--;
        }

        return true;
    }

    private boolean isLetterOrDigit(char source) {
        return (source >= 'A' && source <= 'Z') || (source >= 'a' && source <= 'z') || (source >= '0' && source <= '9');
    }

    private char toLowerCase(char source) {
        if (source >= 'A' && source <= 'Z') {
            return (char) ('a' + (source - 'A'));
        }
        return source;
    }

}
