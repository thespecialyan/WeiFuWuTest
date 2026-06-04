package quick.pager.shop.controller;


import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import quick.pager.shop.model.Banner;
import quick.pager.shop.request.BannerPageRequest;
import quick.pager.shop.response.BannerResponse;
import quick.pager.shop.request.BannerOtherRequest;
import quick.pager.shop.service.BannerService;
import quick.pager.shop.user.response.Response;

import java.util.List;

@RestController
@RequestMapping("/activity")
public class BannerController {
    @Autowired
    private BannerService bannerService;

    @GetMapping(value = "/banner/queryByPk")
    public Response<BannerResponse> queryByPk(@RequestParam("id") Long id) {
        Banner banner = bannerService.getById(id);
        BannerResponse bannerResponse = new BannerResponse();
        BeanUtils.copyProperties(banner, bannerResponse);
        return Response.toResponse(bannerResponse);
    }

    @PostMapping("/banner/list")
    public Response<List<BannerResponse>> queryList(@RequestBody BannerOtherRequest request) {
        return bannerService.queryList(request);
    }

    @PostMapping("/banner/page")
    public Response<List<BannerResponse>> queryPage(@RequestBody BannerPageRequest request) {
        return bannerService.queryPage(request);
    }

}
