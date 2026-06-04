package quick.pager.shop.enums;

/**
 * 排序枚举
 *
 * @author siguiyang
 */
public enum SortEnums implements IEnum<String> {
    DESC("DESC", "倒序"),
    ASC("ASC", "升序");

    private final String code;
    private final String desc;

    SortEnums(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    @Override
    public String getCode() {
        return this.code;
    }

    @Override
    public String getDesc() {
        return this.desc;
    }
}