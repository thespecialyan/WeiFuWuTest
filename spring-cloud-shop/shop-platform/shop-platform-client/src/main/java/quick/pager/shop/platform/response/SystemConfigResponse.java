package quick.pager.shop.platform.response;

import lombok.Data;
import lombok.EqualsAndHashCode;
import quick.pager.shop.user.response.BasicResponse;

@EqualsAndHashCode(callSuper = true)
@Data
public class SystemConfigResponse extends BasicResponse {

    private static final long serialVersionUID = -2876381839457142973L;

    private Long id;

    private String configName;

    private String configType;

    private String description;

    private Boolean configStatus;
}
