package java17.utils.string;

/**
 * @author hhuabin
 * @description 字符串工具类
 * @date 2026-11-26 15:15
 */
public class StringUtils {

    /** 工具类，禁止实例化 */
    private StringUtils() {}

    public static boolean isEmpty(Object str) {
        return str == null || "".equals(str);
    }
}
