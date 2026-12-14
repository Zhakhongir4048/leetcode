package com.lessons.leetcode.hash_table.first_letter_to_appear_twice_2351.solution;

/**
 * Ready
 * <a href="https://leetcode.com/problems/first-letter-to-appear-twice/description/">...</a>
 */
public class FirstLetterToAppearTwice {

    public char repeatedCharacter(String s) {
        boolean[] seen = new boolean[26];
        for (char c : s.toCharArray()) {
            if (seen[c - 'a']) return c;
            seen[c - 'a'] = true;
        }
        return '-';
    }
}
