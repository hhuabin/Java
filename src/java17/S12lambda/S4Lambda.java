package java17.S12lambda;

import java.util.function.Consumer;
import java.util.function.Supplier;

/**
 * @author hhuabin
 * @description
 * @date 2026-12-03 9:13
 */
public class S4Lambda {
    public static void main(String[] args) {
        S4Lambda.testConsumer();
        S4Lambda.testSupplier();
    }

    public static void testConsumer() {
        Consumer<String> consumer = name -> System.out.println(name);
        consumer.accept("张三");
    }

    public static void testSupplier() {
        Supplier<String> supplier = () -> "Hello";

        String result = supplier.get();

        System.out.println(result);           // Hello
    }
}
