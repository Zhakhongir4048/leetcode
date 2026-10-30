package com.lessons.leetcode;

import com.lessons.leetcode.binary_search_tree.TreeNode;

public class Test2 {

    public static void main(String[] args) {
//        TreeNode root = new TreeNode(1);
//        root.left = new TreeNode(0);
//        root.left.left = new TreeNode(0);
//        root.left.right = new TreeNode(1);
//
//        root.right = new TreeNode(1);
//        root.right.left = new TreeNode(0);
//        root.right.right = new TreeNode(1);
//
//        int sum = new Test2().sumRootToLeaf(root);
//
//        System.out.println(sum);

//        long s = 1000000000L + 1000000000L + 1000000000L + 1000000000L;
//
//        System.out.println(s);

        int num = 978;
        int temp = num;
        int count = 1;

        // считаем количество цифр
        while (temp >= 10) {
            temp /= 10;
            count *= 10;
        }

        int restores = 0;

        // выводим цифры слева направо
        while (count > 0) {
            restores = restores * 10 + (num / count);
            num %= count;
            count /= 10;
        }

        System.out.println(restores);

    }


    public int sumRootToLeaf(TreeNode root) {
        return dfs(root, 0);
    }

    /**
     * Она используется для построения бинарного числа по пути от корня к листу.
     * 📌 Что делает << 1?
     * Оператор << 1 — побитовый сдвиг влево. Он сдвигает все биты числа на 1 позицию влево,
     * то есть умножает число на 2.
     * int x = 5;      // 5 в двоичном: 101
     * x = x << 1;     // получится: 1010 (то есть 10 в десятичной)
     * 📌 Что делает | node.val?
     * Оператор | — побитовая операция ИЛИ. Она добавляет последний бит — 0 или 1.
     * int x = 10;     // 1010
     * x = x | 1;      // 1011 → это 11
     **/
    public int dfs(TreeNode root, int current) {
        if (root == null) return 0;

        current = (current << 1) | root.val;

        if (root.left == null && root.right == null) {
            return current;
        }

        return dfs(root.left, current) + dfs(root.right, current);
    }
}
