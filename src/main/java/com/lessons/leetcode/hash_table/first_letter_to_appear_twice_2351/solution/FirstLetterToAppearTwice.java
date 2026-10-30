package com.lessons.leetcode.hash_table.first_letter_to_appear_twice_2351.solution;

import java.util.HashSet;

/**
 * Ready
 * <a href="https://leetcode.com/problems/first-letter-to-appear-twice/description/">...</a>
 */
public class FirstLetterToAppearTwice {

    public char repeatedCharacter(String s) {
        HashSet<Character> set = new HashSet<>();
        char[] array = s.toCharArray();
        for (char key : array) {
            if (set.contains(key))
                return key;
            set.add(key);
        }
        return '-';
    }
}
