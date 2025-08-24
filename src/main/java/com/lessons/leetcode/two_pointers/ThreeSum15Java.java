package com.lessons.leetcode.two_pointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum15Java {

    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        mergeSort(nums, 0, nums.length - 1);

        for (int first = 0; first < nums.length; first++) {
            if (first > 0 && nums[first] == nums[first - 1]) continue;

            int second = first + 1;
            int third = nums.length - 1;

            while (second < third) {
                int sum = nums[first] + nums[second] + nums[third];

                if (sum > 0) {
                    third--;
                } else if (sum < 0) {
                    second++;
                } else {
                    result.add(Arrays.asList(nums[first], nums[second], nums[third]));
                    second++;
                    third--;
                    while (second < third && nums[second] == nums[second - 1]) second++;
                    while (second < third && nums[third] == nums[third + 1]) third--;
                }
            }
        }
        return result;
    }

    private void mergeSort(int[] nums, int left, int right) {
        if (left >= right) return;
        int mid = (left + right) / 2;
        mergeSort(nums, left, mid);
        mergeSort(nums, mid + 1, right);
        merge(nums, left, mid, right);
    }

    private void merge(int[] nums, int left, int mid, int right) {
        int[] temp = new int[right - left + 1];
        int l = left, r = mid + 1, idx = 0;

        while (l <= mid && r <= right) {
            temp[idx++] = (nums[l] < nums[r]) ? nums[l++] : nums[r++];
        }

        while (l <= mid) temp[idx++] = nums[l++];
        while (r <= right) temp[idx++] = nums[r++];

        for (int i = 0; i < temp.length; i++) {
            nums[left + i] = temp[i];
        }
    }

}
