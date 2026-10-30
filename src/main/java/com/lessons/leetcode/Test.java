package com.lessons.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class Test {

    public static void main(String[] args) {

        int[] ints = sortJumbled(new int[]{8, 9, 4, 0, 2, 1, 3, 5, 7, 6}, new int[]{991, 338, 38});
        System.out.println(Arrays.toString(ints));
    }

    public static int[] sortJumbled(int[] mapping, int[] nums) {
        // Кэш для преобразованных чисел
        Map<Integer, Integer> cache = new HashMap<>();

        // Заполним кэш один раз
        for (int num : nums) {
            cache.put(num, modify(num, mapping));
        }
        mergeSort(0, nums.length - 1, nums, cache);
        return nums;
    }

    public static void mergeSort(int left, int right, int[] nums, Map<Integer, Integer> cache) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(left, mid, nums, cache);
            mergeSort(mid + 1, right, nums, cache);
            merge(left, mid, right, nums, cache);
        }
    }

    private static void merge(int left, int mid, int right, int[] nums, Map<Integer, Integer> cache) {
        int[] temp = new int[right - left + 1];
        int l = left, r = mid + 1, idx = 0;

        while (l <= mid && r <= right) {
            int leftNum = cache.get(nums[l]);
            int rightNum = cache.get(nums[r]);

            if (leftNum <= rightNum) {
                temp[idx++] = nums[l++];
            } else {
                temp[idx++] = nums[r++];
            }
        }

        while (l <= mid) temp[idx++] = nums[l++];
        while (r <= right) temp[idx++] = nums[r++];

        for (int i = 0; i < temp.length; i++) {
            nums[left + i] = temp[i];
        }
    }

    private static int modify(int num, int[] mapping) {
        int temp = num;
        int count = 1;

        // считаем количество цифр
        while (temp >= 10) {
            temp /= 10; // Берем первое число
            count *= 10; // Переход к следующему разряду
        }

        int restores = 0;

        // выводим цифры слева направо
        while (count > 0) {
            int digitM = mapping[(num / count)]; // берём левую цифру
            restores = restores * 10 + digitM; // собираем целое число слева направо
            num %= count; // убираем левую цифру
            count /= 10; // переходим к следующему разряду
        }
        return restores;
    }

    public boolean isPowerOfTwo(int n) {
        if (n == 0) return false;
        if (n == 1) return true;
        if (n % 2 == 1) return false;
        return isPowerOfTwo(n / 2);
    }


    public int uniqueMorseRepresentations(String[] words) {
        Map<Character, String> morseMap = new HashMap<>(26);
        morseMap.put('a', ".-");
        morseMap.put('b', "-...");
        morseMap.put('c', "-.-.");
        morseMap.put('d', "-..");
        morseMap.put('e', ".");
        morseMap.put('f', "..-.");
        morseMap.put('g', "--.");
        morseMap.put('h', "....");
        morseMap.put('i', "..");
        morseMap.put('j', ".---");
        morseMap.put('k', "-.-");
        morseMap.put('l', ".-..");
        morseMap.put('m', "--");
        morseMap.put('n', "-.");
        morseMap.put('o', "---");
        morseMap.put('p', ".--.");
        morseMap.put('q', "--.-");
        morseMap.put('r', ".-.");
        morseMap.put('s', "...");
        morseMap.put('t', "-");
        morseMap.put('u', "..-");
        morseMap.put('v', "...-");
        morseMap.put('w', ".--");
        morseMap.put('x', "-..-");
        morseMap.put('y', "-.--");
        morseMap.put('z', "--..");

        StringBuilder sb = new StringBuilder();

        Set<String> set = new HashSet<>();

        for (int i = 0; i < words.length; i++) {
            char[] word = words[i].toCharArray();
            for (int j = 0; j < word.length; j++) {
                sb.append(morseMap.get(word[j]));
            }
            set.add(sb.toString());
            sb.delete(0, sb.length());
        }

        return set.size();
    }

    public int missingNumber(int[] nums) {
        Queue<Integer> queue = new PriorityQueue<>();
        for (int e : nums)
            queue.add(e);

        boolean isZero = queue.contains(0);

        if (queue.size() == 1) {
            if (queue.peek() == 1) return 0;
            else return queue.poll() + 1;
        }

        while (!queue.isEmpty()) {
            Integer current = queue.poll();
            Integer next = queue.peek();

            if (next != null) {
                if (next - current != 1) return current + 1;
            } else {
                if (isZero) {
                    return current + 1;
                } else {
                    return 0;
                }
            }
        }

        return -1;
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        // m - длина nums1 и n = длина nums2
        // нужно в nums1 делать окончательный результат
        // nums1 имеет длину m + n, где первые m элементов обозначают элементы, которые должны быть объединены,
        // а последние n элементов устанавливаются в 0 и должны игнорироваться.


        // 1, 2, 3
        for (int i = m, j = 0; i < nums1.length; i++, j++) {
            nums1[i] = nums2[j];
        }
        Arrays.sort(nums1);
    }

    public static String reverseWords(String s) {
        StringBuilder sb = new StringBuilder();
        StringBuilder result = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            sb.append(s.charAt(i));
        }

        String[] reverse = sb.toString().split(" ");

        for (int i = reverse.length - 1; i >= 0; i--) {
            if (i == 0) {
                result.append(reverse[i]);
            } else {
                result.append(reverse[i]).append(" ");
            }
        }


        return result.toString();
    }

    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int length = candies.length;
        List<Boolean> result = new ArrayList<>(length);
        TreeSet<Integer> sort = new TreeSet<>();
        for (int candy : candies) {
            sort.add(candy);
        }

        int last = sort.last();

        for (int i = 0; i < length; i++) {
            int find = candies[i] + extraCandies;
            if (find >= last)
                result.add(true);
            else
                result.add(false);
        }
        return result;
    }


}
