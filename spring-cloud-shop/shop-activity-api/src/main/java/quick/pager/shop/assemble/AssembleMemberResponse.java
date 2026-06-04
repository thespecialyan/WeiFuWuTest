package quick.pager.shop.assemble;

import lombok.Data;
import lombok.EqualsAndHashCode;
import quick.pager.shop.user.response.BasicResponse;

import java.time.LocalDateTime;

@EqualsAndHashCode(callSuper = true)
@Data
public class AssembleMemberResponse extends BasicResponse {
    private static final long serialVersionUID = 2129843004649697765L;

    private Long id;

    private Long activityId;

    private Long recordId;

    private String phone;

    private String username;

    private Boolean master;

    private int status;

    private LocalDateTime groupTime;
}
