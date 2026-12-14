package com.lessons.leetcode.hash_table.existence_of_a_substring_in_a_string_and_its_reverse_3083.solution;

/**
 * Ready
 * <a href="https://leetcode.com/problems/existence-of-a-substring-in-a-string-and-its-reverse/description/">...</a>
 */
public class ExistenceOfASubstringInAStringAndItsReverse {

    public boolean isSubstringPresent(String s) {
        char[] charArray = s.toCharArray();
        for (int i = 0, j = charArray.length - 1; i < j; i++, j--) {
            char current = charArray[i];
            char forReplace = charArray[j];
            charArray[i] = forReplace;
            charArray[j] = current;
        }
        String reverse = new String(charArray);
        for (int i = 0, j = 1; j < s.length(); i++, j++)
            if (reverse.contains(s.substring(i, j + 1))) return true;
        return false;
    }
}
