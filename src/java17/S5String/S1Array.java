package java17.S5String;

import java.util.Arrays;
import java.util.List;

/**
 * @author hhuabin
 * @description 原始数组使用
 * @date 2026-11-26 12:33
 */
public class S1Array {

    public static void main(String[] args) {
        // S1Array.isArrayEquals();

        // S1Array.forEachArray();

        S1Array.arrayToString();

        // S1Array.arrayToList();

    }

    public static void isArrayEquals() {
        int[] a = {1, 2, 3};
        int[] b = {1, 2, 3};

        System.out.println(Arrays.equals(a, b));     // true
    }

    public static void forEachArray() {
        int[] arr = {10, 20, 30, 40};

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }

        // 增强 for 循环，该方式没有下标
        for (int num : arr) {
            System.out.println(num);
        }
    }

    public static void arrayToString() {
        int[] arr = {1, 2, 3};
        String str = Arrays.toString(arr);

        System.out.println(str);          // [1, 2, 3]
        System.out.println(arr);          // [I@4eec7777
    }

    public static void arrayToList() {
        Integer[] arr = {1, 2, 3};

        List<Integer> list = Arrays.asList(arr);

        // List 可以修改元素，但不能增加、删除元素
        list.set(0, 10);

        System.out.println(list.toString());       // [10, 2, 3]
    }
}
