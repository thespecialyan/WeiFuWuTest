package quick.pager.shop.enums;

/**
 * 枚举接口
 *
 * @param <T> 枚举值类型
 * @author siguiyang
 */
public interface IEnum<T> {

    /**
     * 返回枚举类型
     *
     * @return T
     */
    T getCode();

    /**
     * 枚举对应的说明
     *
     * @return 说明
     */
    String getDesc();
}