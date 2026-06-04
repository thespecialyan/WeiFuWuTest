package quick.pager.shop.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import quick.pager.shop.assemble.AssembleMemberPageRequest;
import quick.pager.shop.service.AssembleService;
import quick.pager.shop.user.response.Response;

/**
 * 拼团
 *
 * @author siguiyang
 * @version 3.0
 */
@RestController
@RequestMapping("/activity")
public class AssembleController {
    @Autowired
    private AssembleService assembleService;
    /*
       待实现功能
         一键拼团功能
     */

    /**
     * 参与拼团的成员
     *
     * @param request 请求参数
     */
    @PostMapping("/assemble/members")
    public Response members(@RequestBody AssembleMemberPageRequest request) {
        return assembleService.members(request);
    }

    /*
      退团功能
     */

}
