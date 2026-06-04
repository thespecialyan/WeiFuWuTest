package quick.pager.shop.platform.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import quick.pager.shop.platform.fallback.SystemConfigClientFallback;
import quick.pager.shop.platform.model.SystemConfigPageRequest;
import quick.pager.shop.platform.response.SystemConfigResponse;
import quick.pager.shop.user.response.Response;

/**
 * 暴露服务系统配置
 *
 * @author siguiyang
 * @version 3.0
 */
@FeignClient(value = "shop-platform", url = "http://localhost:8081", path = "/platform")
public interface SystemConfigClient {

    /**
     * 查询配置列表分页
     */
    @RequestMapping(value = "/config/page", method = RequestMethod.POST)
    Response<List<SystemConfigResponse>> queryPage(@RequestBody SystemConfigPageRequest request);
}
