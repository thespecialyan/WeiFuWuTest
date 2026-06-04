package quick.pager.shop.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import quick.pager.shop.assemble.AssembleMemberPageRequest;
import quick.pager.shop.assemble.AssembleMemberResponse;
import quick.pager.shop.mapper.AssembleActivityMemberMapper;
import quick.pager.shop.model.AssembleActivityMember;
import quick.pager.shop.service.ActivityService;
import quick.pager.shop.service.AssembleService;
import quick.pager.shop.user.response.Response;

import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
public class AssembleServiceImpl implements AssembleService {

    @Autowired
    private AssembleActivityMemberMapper assembleActivityMemberMapper;

    @Autowired
    private ActivityService activityService;

    @Override
    public Response<List<AssembleMemberResponse>> members(AssembleMemberPageRequest request) {

        if(activityService.nonExists(request.getActivityId())){
            return Response.toError(1000,"活动不存在");
        }

        LambdaQueryWrapper<AssembleActivityMember> qw = new LambdaQueryWrapper<AssembleActivityMember>()
                .eq(AssembleActivityMember::getDeleteStatus,Boolean.FALSE)
                .eq(Objects.nonNull(request.getActivityId()), AssembleActivityMember::getActivityId, request.getActivityId())
                .eq(StringUtils.isNotEmpty(request.getPhone()), AssembleActivityMember::getPhone, request.getPhone())
                .orderByDesc(AssembleActivityMember::getUpdateTime);;
        //select * from asm where delstatus = false and activityId = ? orderby getTime desc;
        Long total = assembleActivityMemberMapper.selectCount(qw);
        List<AssembleMemberResponse> result = Collections.emptyList();
        if (0 < total) {

            List<AssembleActivityMember> records = assembleActivityMemberMapper.selectPage(new Page<>(request.getPage(), request.getPageSize(), false), qw)
                    .getRecords();
            result = records.stream().map(this::convert).collect(Collectors.toList());
        }

        return Response.toResponse(result, total);
    }

    private AssembleMemberResponse convert(AssembleActivityMember member) {
        AssembleMemberResponse response = new AssembleMemberResponse();
        if(member == null){
            return null;
        }
        BeanUtils.copyProperties(member,response);
        return response;
    }
}
