package quick.pager.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.CollectionUtils;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import com.alibaba.fastjson.JSON;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quick.pager.shop.mapper.ActivityMapper;
import quick.pager.shop.model.Activity;
import quick.pager.shop.platform.client.SystemConfigClient;
import quick.pager.shop.platform.model.SystemConfigPageRequest;
import quick.pager.shop.platform.response.SystemConfigResponse;
import quick.pager.shop.request.ActivityOtherRequest;
import quick.pager.shop.request.ActivityPageRequest;
import quick.pager.shop.request.ActivitySaveRequest;
import quick.pager.shop.response.ActivityResponse;
import quick.pager.shop.service.ActivityService;
import quick.pager.shop.user.response.Response;
import quick.pager.shop.utils.DateUtils;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@Slf4j
public class ActivityServiceImpl extends ServiceImpl<ActivityMapper, Activity> implements ActivityService {

    @Autowired
    private SystemConfigClient systemConfigClient;

    @Override
    public boolean nonExists(Long activityId) {
        Activity activity = this.getBaseMapper().selectById(activityId);
        return Objects.isNull(activity) || activity.getDeleteStatus();
    }

    @Override
    public Response<ActivityResponse> queryInfo(long activityId) {
        Activity activity = this.getBaseMapper().selectById(activityId);
        return Response.toResponse(this.convert(activity));
    }

    @Override
    public Response<Long> create(ActivitySaveRequest request) {
        Activity activity = this.convert(request);
        activity.setState(Boolean.FALSE);
        activity.setCreateTime(DateUtils.dateTime());
        activity.setUpdateTime(DateUtils.dateTime());
        activity.setDeleteStatus(Boolean.FALSE);
        this.getBaseMapper().insert(activity);
        return Response.toResponse(activity.getId());
    }

    @Override
    public Response<Long> modify(ActivitySaveRequest request) {
        Activity activity = this.convert(request);
        activity.setUpdateTime(DateUtils.dateTime());
        this.getBaseMapper().update(activity,new LambdaQueryWrapper<Activity>()
                .eq(Activity::getId,request.getId()));
        return Response.toResponse(activity.getId());
    }

    @Override
    public Response<List<ActivityResponse>> queryList(final ActivityOtherRequest request) {
        LambdaQueryWrapper<Activity> qw = new LambdaQueryWrapper<Activity>()
                .eq(Activity::getState, Boolean.TRUE)
                .likeRight(StringUtils.isNotEmpty(request.getKeyword()), Activity::getActivityName, request.getKeyword())
                .eq(StringUtils.isNotEmpty(request.getName()), Activity::getActivityName, request.getName())
                .eq(Objects.nonNull(request.getActivityType()), Activity::getActivityType, request.getActivityType())
                .between(CollectionUtils.isNotEmpty(request.getRange()), Activity::getBeginTime, request.getRange().get(0),
                        request.getRange().get(1));
        //where state = true and ...
        List<Activity> list = this.getBaseMapper().selectList(qw);
        return Response.toResponse(list.stream().map(this::convert).collect(Collectors.toList()));
    }

    @Override
    public Response<List<ActivityResponse>> queryPage(ActivityPageRequest request) {
        log.info("请求参数 {}", JSON.toJSONString(request));
        // 暂时注释 Feign 调用，shop-platform 服务端尚未实现
        // Response<List<SystemConfigResponse>> listResponse = systemConfigClient.queryPage(new SystemConfigPageRequest());
        // System.out.println(listResponse);

        LambdaQueryWrapper<Activity> qw = new LambdaQueryWrapper<Activity>()
                .likeRight(StringUtils.isNotEmpty(request.getKeyword()), Activity::getActivityName, request.getKeyword())
                .eq(StringUtils.isNotEmpty(request.getName()), Activity::getActivityName, request.getName())
                .eq(Objects.nonNull(request.getState()), Activity::getState, request.getState())
                .eq(Objects.nonNull(request.getActivityType()), Activity::getActivityType, request.getActivityType());
        if(CollectionUtils.isNotEmpty(request.getRange())){
            qw.between(Activity::getBeginTime,DateUtils.parseLocalDateTime(request.getRange().get(0)), DateUtils.parseLocalDateTime(request.getRange().get(1)));
        }
        Response<List<Activity>> response = this.toPage(request.getPage(), request.getPageSize(), qw);

        return Response.toResponse(response.getData().stream().map(this::convert).collect(Collectors.toList()),response.getTotal());

    }

    public Activity convert(ActivitySaveRequest request){
        if(request == null){
            return null;
        }
        Activity activity = new Activity();
        BeanUtils.copyProperties(request,activity);
        return activity;
    }
    public ActivityResponse convert(Activity activity){
        if (activity == null) {
            return null;
        }
        ActivityResponse response = new ActivityResponse();
        BeanUtils.copyProperties(activity, response);
        return response;
    }
}
