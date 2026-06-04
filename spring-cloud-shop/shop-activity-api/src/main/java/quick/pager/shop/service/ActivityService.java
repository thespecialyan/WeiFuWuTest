package quick.pager.shop.service;

import quick.pager.shop.model.Activity;
import quick.pager.shop.request.ActivityOtherRequest;
import quick.pager.shop.request.ActivityPageRequest;
import quick.pager.shop.request.ActivitySaveRequest;
import quick.pager.shop.response.ActivityResponse;
import quick.pager.shop.user.response.Response;

import java.util.List;

public interface ActivityService extends IService<Activity> {
    /**
     * 验证活动是否存在
     */
    boolean nonExists(Long activityId);

    /**
     * 活动详情
     */
    Response<ActivityResponse> queryInfo(long activityId);

    /**
     * 创建活动
     *
     * @param request 请求参数
     */
    Response<Long> create(ActivitySaveRequest request);

    /**
     * 修改活动
     *
     * @param request 请求参数
     */
    Response<Long> modify( ActivitySaveRequest request);


    /**
     * 查询商品活动列表
     *
     * @param request 请求参数
     */
    Response<List<ActivityResponse>> queryList(ActivityOtherRequest request);

    /**
     * 查询商品活动列表分页
     *
     * @param request 请求参数
     */
    Response<List<ActivityResponse>> queryPage( ActivityPageRequest request);
}
