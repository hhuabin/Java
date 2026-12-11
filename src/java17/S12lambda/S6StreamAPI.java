package java17.S12lambda;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author hhuabin
 * @description
 * @date 2026-12-03 9:15
 */
public class S6StreamAPI {
    public static void main(String[] args) {

        List<String> names = new ArrayList<>(Arrays.asList("张三", "李四", "王五"));

        // JDK 9+
        // List<String> names = new ArrayList<>(List.of("张三", "李四", "王五"));
    }
}
