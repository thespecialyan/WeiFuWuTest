package quick.pager.shop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.web.bind.annotation.*;
import quick.pager.shop.request.ActivityOtherRequest;
import quick.pager.shop.request.ActivityPageRequest;
import quick.pager.shop.request.ActivitySaveRequest;
import quick.pager.shop.response.ActivityResponse;
import quick.pager.shop.service.ActivityService;
import quick.pager.shop.user.response.Response;

import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;


    /**
     * 获取活动
     *
     * @param activityId 活动Id
     */
    @GetMapping("/master/{activityId}")
    public Response<ActivityResponse> info(@PathVariable("activityId") Long activityId) {
        return activityService.queryInfo(activityId);
    }

    /**
     * 活动创建
     */
    @PostMapping("/master/create")
    public Response<Long> create(@RequestBody ActivitySaveRequest request){
        return activityService.create(request);
    }
    /**
     * 活动修改
     */
    @PutMapping("/master/modify")
    public Response<Long> modify(@RequestBody ActivitySaveRequest request){
        Assert.isTrue(Objects.nonNull(request.getId()),"网络出了点小问题");
        return activityService.modify(request);
    }

    /**
     * 活动列表
     *
     * @param request 请求参数
     */
    @PostMapping("/master/list")
    public Response<List<ActivityResponse>> list(@RequestBody ActivityOtherRequest request) {
        return activityService.queryList(request);
    }


    @PostMapping("/master/page")
    public Response<List<ActivityResponse>> page(@RequestBody ActivityPageRequest request) {
        return activityService.queryPage(request);
    }

}