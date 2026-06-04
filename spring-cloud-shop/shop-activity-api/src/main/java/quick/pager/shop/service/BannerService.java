package quick.pager.shop.service;

import quick.pager.shop.model.Banner;
import quick.pager.shop.request.BannerOtherRequest;
import quick.pager.shop.request.BannerPageRequest;
import quick.pager.shop.response.BannerResponse;
import quick.pager.shop.user.response.Response;

import java.util.List;

public interface BannerService extends IService<Banner>{

    Response<List<BannerResponse>> queryList(BannerOtherRequest request);

    Response<List<BannerResponse>> queryPage(BannerPageRequest request);
}
