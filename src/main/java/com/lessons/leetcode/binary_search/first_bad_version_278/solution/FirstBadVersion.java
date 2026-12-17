package com.lessons.leetcode.binary_search.first_bad_version_278.solution;

public class FirstBadVersion extends VersionControl {

    public int firstBadVersion(int n) {
        int left = 0;
        int right = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (isBadVersion(mid)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left;
    }

}

class VersionControl {
    public boolean isBadVersion(int n) {
        if (n > 10) throw new IllegalArgumentException("Максимальное кол-во 10");
        return switch (n) {
            case 1, 2, 3, 4, 5, 7, 9, 10 -> false;
            default -> true;
        };
    }
}