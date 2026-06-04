package quick.pager.shop.service.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.toolkit.StringUtils;
import com.google.common.collect.Lists;
import org.apache.commons.beanutils.ConvertUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import quick.pager.shop.mapper.BannerMapper;
import quick.pager.shop.model.Banner;
import quick.pager.shop.request.BannerOtherRequest;
import quick.pager.shop.request.BannerPageRequest;
import quick.pager.shop.response.BannerResponse;
import quick.pager.shop.service.BannerService;
import quick.pager.shop.user.response.Response;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class BannerServiceImpl extends ServiceImpl<BannerMapper, Banner> implements BannerService {

    @Autowired
    private RedisTemplate<String, String> redisTemplate;

    private final ObjectMapper objectMapper;

    public BannerServiceImpl() {
        // 配置 ObjectMapper 支持 Java 8 时间类型
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
    }

    @Override
    public Response<List<BannerResponse>> queryList(BannerOtherRequest request) {
        String cacheKey = "APP:BANNER_PREFIX:";
        
        // 1. 先从 Redis 读取缓存
        List<String> cachedList = redisTemplate.opsForList().range(cacheKey, 0, -1);
        if (cachedList != null && !cachedList.isEmpty()) {
            List<BannerResponse> result = cachedList.stream()
                    .map(json -> {
                        try {
                            return objectMapper.readValue(json, BannerResponse.class);
                        } catch (Exception e) {
                            throw new RuntimeException("JSON反序列化失败", e);
                        }
                    })
                    .collect(Collectors.toList());
            return Response.toResponse(result);
        }
        
        // 2. 缓存未命中，查询数据库
        LambdaQueryWrapper<Banner> qw = toQuery(request.getTitle(), request.getBannerType(), request.getBannerStatus());
        List<Banner> banners = this.getBaseMapper().selectList(qw);
        List<BannerResponse> responseList = banners.stream().map(this::convert).collect(Collectors.toList());
        
        // 3. 将结果写入 Redis，并设置过期时间（30 分钟）
        responseList.forEach(response -> {
            try {
                redisTemplate.opsForList().leftPush(cacheKey, objectMapper.writeValueAsString(response));
            } catch (Exception e) {
                throw new RuntimeException("JSON序列化失败", e);
            }
        });
        redisTemplate.expire(cacheKey, 30, java.util.concurrent.TimeUnit.MINUTES);
        
        return Response.toResponse(responseList);
    }

    @Override
    public Response<List<BannerResponse>> queryPage(BannerPageRequest request) {
        LambdaQueryWrapper<Banner> qw = toQuery(request.getTitle(), request.getBannerType(), null);
        Response<List<Banner>> page = this.toPage(request.getPage(), request.getPageSize(), qw);
        return Response.toResponse(page.getData().stream().map(this::convert).collect(Collectors.toList()), page.getTotal());
    }

    private LambdaQueryWrapper<Banner> toQuery(String title, String bannerType, Boolean bannerStatus){
        return new LambdaQueryWrapper<Banner>().likeRight(StringUtils.isNotEmpty(title),Banner::getTitle,title)
                .eq(StringUtils.isNotEmpty(bannerType),Banner::getBannerType,bannerType)
                .eq(Objects.nonNull(bannerStatus), Banner::getBannerStatus, bannerStatus)
                .orderByDesc(Banner::getUpdateTime);
    }
    public BannerResponse convert(Banner banner){
        BannerResponse response = new BannerResponse();
        BeanUtils.copyProperties(banner,response);
        if(StringUtils.isNotBlank(banner.getShareChannel())){
            response.setShareChannel(
                    Stream.of((String[]) ConvertUtils.convert(banner.getShareChannel().split(","), String.class))
                            .collect(Collectors.toList()));
        }else {
            response.setShareChannel(Lists.newArrayList());
        }
        return response;
    }
}
