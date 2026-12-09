package java17.S12lambda;

import java.util.Optional;

/**
 * @author hhuabin
 * @description
 * @date 2026-12-03 15:51
 */
public class S7Optional {
    public static void main(String[] args) {
        S7Optional.testOptionalCreate();
        S7Optional.testOptionalMethods();
    }

    public static void testOptionalCreate() {
        Optional<String> optional1 = Optional.of("张三");

        System.out.println(optional1);         // Optional[张三]


        String name = null;

        Optional<String> optional2 = Optional.ofNullable(name);

        System.out.println(optional2);         // Optional.empty


        Optional<String> optional3 = Optional.empty();

        System.out.println(optional3);         // Optional.empty
    }

    public static void testOptionalMethods() {
        Optional<String> optional = Optional.ofNullable(null);

        // get()：没有值时抛出 NoSuchElementException
        // optional.get();

        // orElse()：没有值时返回默认值
        String name1 = optional.orElse("默认用户");
        System.out.println(name1);
    }
}
