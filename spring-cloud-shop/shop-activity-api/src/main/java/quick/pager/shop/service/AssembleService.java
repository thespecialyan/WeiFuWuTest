package quick.pager.shop.service;


import quick.pager.shop.assemble.AssembleMemberPageRequest;
import quick.pager.shop.assemble.AssembleMemberResponse;
import quick.pager.shop.user.response.Response;

import java.util.List;

/**
 * 拼团活动
 *
 * @author siguiyang
 */
public interface AssembleService {


    /**
     * 参与拼团成员
     *
     * @param request 请求参数
     * @return 拼团参与人员
     */
    Response<List<AssembleMemberResponse>> members(AssembleMemberPageRequest request);
}
