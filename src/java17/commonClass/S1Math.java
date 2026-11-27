package java17.commonClass;

import java.util.concurrent.ThreadLocalRandom;

/**
 * @author hhuabin
 * @description
 * @date 2026-11-27 10:00
 */
public class S1Math {

    public static void main(String[] args) {
        System.out.println(S1Math.clamp(100, 10, 1000));

        System.out.println(S1Math.randomIntInRange(1, 10));
    }

    /**
     * 将数值限制在指定区间内
     * @param val 需要限制的值
     * @param min 区间最小值
     * @param max 区间最大值
     * @return 限制后的值
     */
    public static int clamp(int val, int min, int max) {
        return Math.min(Math.max(val, min), max);
    }

    public static double clamp(double val, double min, double max) {
        return Math.min(Math.max(val, min), max);
    }

    /**
     * 获取一个区间内的随机整数
     * @param min 区间最小整数
     * @param max 区间最大整数
     * @return 区间内的随机整数
     */
    public static int randomIntInRange(int min, int max) {
        return ThreadLocalRandom.current().nextInt(min, max + 1);
    }
}
