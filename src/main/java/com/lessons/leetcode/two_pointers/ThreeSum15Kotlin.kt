package com.lessons.leetcode.two_pointers

class ThreeSum15Kotlin {

    fun threeSum(nums: IntArray): List<List<Int>> {
        val res = mutableListOf<List<Int>>()
        mergeSort(nums, 0, nums.lastIndex)

        for (i in nums.indices) {
            if (i > 0 && nums[i] == nums[i - 1]) continue

            var j = i + 1
            var k = nums.lastIndex

            while (j < k) {
                val total = nums[i] + nums[j] + nums[k]
                when {
                    total > 0 -> k--
                    total < 0 -> j++
                    else -> {
                        res.add(listOf(nums[i], nums[j], nums[k]))
                        j++
                        k--
                        while (j < k && nums[j] == nums[j - 1]) j++
                        while (j < k && nums[k] == nums[k + 1]) k--
                    }
                }
            }
        }
        return res
    }

    private fun mergeSort(arr: IntArray, left: Int, right: Int) {
        if (left >= right) return
        val mid = (left + right) / 2
        mergeSort(arr, left, mid)
        mergeSort(arr, mid + 1, right)
        merge(arr, left, mid, right)
    }

    private fun merge(arr: IntArray, left: Int, mid: Int, right: Int) {
        val tmp = IntArray(right - left + 1)
        var l = left
        var r = mid + 1
        var c = 0

        while (l <= mid && r <= right) {
            tmp[c++] = if (arr[l] < arr[r]) arr[l++] else arr[r++]
        }
        while (l <= mid) tmp[c++] = arr[l++]
        while (r <= right) tmp[c++] = arr[r++]

        for (t in tmp.indices) {
            arr[left + t] = tmp[t]
        }
    }

}
