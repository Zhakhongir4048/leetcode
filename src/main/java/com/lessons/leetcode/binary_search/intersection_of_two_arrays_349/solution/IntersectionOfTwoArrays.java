package com.lessons.leetcode.binary_search.intersection_of_two_arrays_349.solution;

import java.util.Arrays;
import java.util.HashSet;

public class IntersectionOfTwoArrays {

    public int[] intersection(int[] nums1, int[] nums2) {
        int ar1 = nums1.length;
        int ar2 = nums2.length;
        if (ar1 < ar2) {
            Arrays.sort(nums1);
            return build(nums1, nums2);
        } else {
            Arrays.sort(nums2);
            return build(nums2, nums1);
        }
    }

    private int[] build(int[] sorted, int[] search) {
        HashSet<Integer> set = new HashSet<>();
        for (Integer el : search) {
            if (set.contains(el))
                continue;
            int left = 0;
            int right = sorted.length - 1;
            while (left <= right) {
                int mid = left + (right - left) / 2;
                if (sorted[mid] == el) {
                    set.add(el);
                    break;
                } else if (sorted[mid] < el) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        int[] result = new int[set.size()];
        int i = 0;
        for (Integer e : set) {
            result[i++] = e;
        }
        return result;
    }
}
