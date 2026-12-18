package com.lessons.leetcode.binary_search.guess_number_374.solution;

public class GuessGame implements GuessGameApi {

    int pick = 6;

    @Override
    public int guess(int num) {
        return Integer.compare(num, pick);
    }

}