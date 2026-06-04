package quick.pager.shop.platform.fallback;

import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.openfeign.FallbackFactory;
import org.springframework.stereotype.Component;
import quick.pager.shop.platform.client.SystemConfigClient;
import quick.pager.shop.platform.model.SystemConfigPageRequest;
import quick.pager.shop.platform.response.SystemConfigResponse;
import quick.pager.shop.user.response.Response;

import java.util.List;

@Component
@Slf4j
public class SystemConfigClientFallback implements FallbackFactory<SystemConfigClient> {

    @Override
    public SystemConfigClient create(Throwable cause) {
        return new SystemConfigClient() {

            @Override
            public Response<List<SystemConfigResponse>> queryPage(SystemConfigPageRequest request) {
                log.error("SystemConfigClient.queryPage 进入熔断措施 msg = {}", cause.getMessage());
                return Response.toError(3000,"网络出了点小问题");
            }
        };
    }
}
